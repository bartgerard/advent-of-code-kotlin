// Shared helpers for the algorithm explainers. Exposes window.Explainer.
(() => {
  const KEYWORDS = new Set([
    "val", "var", "fun", "if", "else", "when", "for", "while", "in", "return", "class", "data", "object",
    "private", "override", "operator", "infix", "true", "false", "null", "is", "as", "by", "import", "package",
    "companion", "suspend", "tailrec", "inline", "break", "continue", "do", "this", "it", "init", "internal",
  ]);

  const escapeHtml = s => s.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");

  // Tiny Kotlin highlighter: comments, strings, numbers, keywords. Good enough for short snippets.
  function highlight(source) {
    const pattern = /(\/\/[^\n]*|\/\*[\s\S]*?\*\/)|("(?:[^"\\\n]|\\.)*"|'(?:[^'\\\n]|\\.)')|\b(\d[\d_]*L?)\b|\b([A-Za-z_]\w*)\b/g;
    let out = "", last = 0, m;
    while ((m = pattern.exec(source))) {
      out += escapeHtml(source.slice(last, m.index));
      const [text, com, str, num, word] = m;
      if (com) out += `<span class="tok-com">${escapeHtml(text)}</span>`;
      else if (str) out += `<span class="tok-str">${escapeHtml(text)}</span>`;
      else if (num) out += `<span class="tok-num">${text}</span>`;
      else if (word && KEYWORDS.has(word)) out += `<span class="tok-kw">${text}</span>`;
      else out += escapeHtml(text);
      last = m.index + text.length;
    }
    return out + escapeHtml(source.slice(last));
  }

  // Strips the common leading indentation so snippets can be indented inside the HTML.
  function dedent(text) {
    const lines = text.replace(/^\n+|\s+$/g, "").split("\n");
    const indent = Math.min(...lines.filter(l => l.trim()).map(l => l.match(/^ */)[0].length));
    return lines.map(l => l.slice(indent)).join("\n");
  }

  function highlightAll(root = document) {
    root.querySelectorAll("pre > code.kotlin").forEach(el => {
      el.innerHTML = highlight(dedent(el.textContent));
    });
  }

  const cssVar = name => getComputedStyle(document.documentElement).getPropertyValue(name).trim();

  // Calls render on theme changes, so SVG/canvas colors read from CSS tokens stay correct.
  function onThemeChange(render) {
    matchMedia("(prefers-color-scheme: dark)").addEventListener("change", render);
    new MutationObserver(render).observe(document.documentElement, { attributes: true, attributeFilter: ["data-theme"] });
  }

  const reducedMotion = () => matchMedia("(prefers-reduced-motion: reduce)").matches;

  /**
   * Step-by-step player for precomputed frames.
   *
   * frames:    () => array of frames (called again on restart). A frame may carry `text` (plain) or `html`,
   *            shown in the narration box for that step.
   * render:    (frame, index, frames) => void, draws the frame.
   * controls:  element the player UI is appended to.
   * narration: optional element that receives each frame's text; defaults to a box created inside controls.
   * start:     frame shown on load, so a demo can open in a meaningful state.
   * interval:  milliseconds per step while playing.
   *
   * UI: Back / Play / Step buttons, a scrubber, "step i of n", and ←/→/space keys while the player has focus.
   */
  function stepper({ frames, render, controls, narration, interval = 700, start = 0 }) {
    let list = frames(), index = Math.min(start, list.length - 1), timer = null;

    const box = document.createElement("div");
    box.className = "player";
    box.tabIndex = 0;
    box.setAttribute("aria-label", "Step-by-step player, use the arrow keys to step");
    box.innerHTML = `
      <div class="buttons">
        <button type="button" class="btn ghost" data-act="back" aria-label="Previous step">◀ Back</button>
        <button type="button" class="btn" data-act="play">Play</button>
        <button type="button" class="btn ghost" data-act="step" aria-label="Next step">Step ▶</button>
      </div>
      <div class="scrub">
        <input type="range" min="0" value="0" aria-label="Step">
        <span class="counter"></span>
      </div>`;
    controls.appendChild(box);
    if (!narration) {
      narration = document.createElement("p");
      narration.className = "narration";
      controls.appendChild(narration);
    }
    narration.setAttribute("aria-live", "polite");

    const back = box.querySelector('[data-act="back"]');
    const play = box.querySelector('[data-act="play"]');
    const step = box.querySelector('[data-act="step"]');
    const scrub = box.querySelector("input");
    const counter = box.querySelector(".counter");

    const last = () => list.length - 1;
    const draw = () => {
      const frame = list[index];
      render(frame, index, list);
      if (frame && frame.html != null) narration.innerHTML = frame.html;
      else narration.textContent = (frame && frame.text) || "";
      back.disabled = index === 0;
      step.disabled = index >= last();
      scrub.max = String(last());
      scrub.value = String(index);
      counter.textContent = `step ${index + 1} of ${list.length}`;
      play.textContent = timer ? "Pause" : index >= last() ? "Replay" : "Play";
    };
    const stop = () => { clearInterval(timer); timer = null; };
    const go = i => { index = Math.max(0, Math.min(last(), i)); if (index >= last()) stop(); draw(); };

    play.addEventListener("click", () => {
      if (timer) { stop(); draw(); return; }
      if (index >= last()) index = 0;
      if (reducedMotion()) { go(last()); return; }
      timer = setInterval(() => go(index + 1), interval);
      draw();
    });
    step.addEventListener("click", () => { stop(); go(index + 1); });
    back.addEventListener("click", () => { stop(); go(index - 1); });
    scrub.addEventListener("input", () => { stop(); go(Number(scrub.value)); });
    box.addEventListener("keydown", e => {
      if (e.target === scrub) return;
      if (e.key === "ArrowRight") { stop(); go(index + 1); e.preventDefault(); }
      else if (e.key === "ArrowLeft") { stop(); go(index - 1); e.preventDefault(); }
      else if (e.key === " " && e.target === box) { play.click(); e.preventDefault(); }
    });
    onThemeChange(draw);
    draw();
    return {
      // Recomputes the frames (e.g. after the input changed) and shows frame `at` (default 0).
      restart(at = 0) { stop(); list = frames(); index = Math.min(at, last()); draw(); },
      redraw: draw,
      get index() { return index; },
      get frames() { return list; },
    };
  }

  // SVG element factory: svg("circle", { cx: 1, r: 2 }, parent).
  function svg(tag, attrs = {}, parent) {
    const el = document.createElementNS("http://www.w3.org/2000/svg", tag);
    for (const [k, v] of Object.entries(attrs)) el.setAttribute(k, v);
    if (parent) parent.appendChild(el);
    return el;
  }

  function log(list, text, cls = "") {
    const li = document.createElement("li");
    li.textContent = text;
    if (cls) li.className = cls;
    list.appendChild(li);
    list.scrollTop = list.scrollHeight;
  }

  window.Explainer = { highlight, highlightAll, cssVar, onThemeChange, reducedMotion, stepper, svg, log };
  document.addEventListener("DOMContentLoaded", () => highlightAll());
})();

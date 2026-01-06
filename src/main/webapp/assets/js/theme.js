const THEME_KEY = "minishop_theme";

function applyTheme(theme) {
  const next = theme === "dark" ? "dark" : "light";
  document.body.classList.remove("light-theme", "dark-theme");
  document.body.classList.add(next + "-theme");
  return next;
}

document.addEventListener("DOMContentLoaded", function () {
  const saved = localStorage.getItem(THEME_KEY) || "light";
  let current = applyTheme(saved);

  const toggle = document.createElement("button");
  toggle.type = "button";
  toggle.className = "button";
  toggle.style.position = "fixed";
  toggle.style.top = "12px";
  toggle.style.right = "12px";
  toggle.style.zIndex = "1000";
  toggle.textContent = current === "dark" ? "Light Mode" : "Dark Mode";

  toggle.addEventListener("click", function () {
    current = current === "dark" ? "light" : "dark";
    current = applyTheme(current);
    localStorage.setItem(THEME_KEY, current);
    toggle.textContent = current === "dark" ? "Light Mode" : "Dark Mode";
  });

  document.body.appendChild(toggle);
});

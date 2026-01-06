document.addEventListener("DOMContentLoaded", function () {
  if (window.isLoggedIn === true) {
    let items = [];
    try {
      const raw = localStorage.getItem("minishop_cart");
      if (raw) {
        const parsed = JSON.parse(raw);
        if (Array.isArray(parsed)) {
          items = parsed;
        }
      }
    } catch (e) {
      items = [];
    }

    if (items.length > 0) {
      const base = window.appContext || "";
      fetch(base + "/app/cart/merge", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(items)
      })
        .then(function (response) {
          if (response.ok) {
            localStorage.removeItem("minishop_cart");
            location.reload();
          }
        })
        .catch(function () {
        });
    }
  }
});

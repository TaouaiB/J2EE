const LOCAL_CART_KEY = "minishop_cart";

function getLocalCart() {
  try {
    const raw = localStorage.getItem(LOCAL_CART_KEY);
    if (!raw) {
      return [];
    }
    const parsed = JSON.parse(raw);
    return Array.isArray(parsed) ? parsed : [];
  } catch (e) {
    return [];
  }
}

function saveLocalCart(items) {
  try {
    localStorage.setItem(LOCAL_CART_KEY, JSON.stringify(items || []));
  } catch (e) {
  }
}

function addToLocalCart(productId, qty) {
  const items = getLocalCart();
  const normalizedQty = qty > 0 ? qty : 1;
  const id = Number(productId);
  if (!Number.isFinite(id)) {
    return;
  }
  const existing = items.find((item) => item.productId === id);
  if (existing) {
    existing.quantity += normalizedQty;
  } else {
    items.push({ productId: id, quantity: normalizedQty });
  }
  saveLocalCart(items);
}

function getCustomerId() {
    return localStorage.getItem("customerId");
}

function showToast(message) {
    const t = document.createElement("div");
    t.className = "toast";
    t.innerText = message;
    document.body.appendChild(t);
    setTimeout(() => t.remove(), 1500);
}

async function api(url, options) {
    const res = await fetch(url, options);
    if (!res.ok) {
        throw new Error(await res.text());
    }
    return res.json();
}

function postJson(url, data) {
    return api(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });
}

function getCart() {
    return JSON.parse(localStorage.getItem("cart") || "[]");
}

function saveCart(cart) {
    localStorage.setItem("cart", JSON.stringify(cart));
}

function clearCart() {
    localStorage.removeItem("cart");
}

function addToCart(line) {
    const cart = getCart();
    const same = cart.find(c =>
        c.furnitureId === line.furnitureId &&
        c.woodId === line.woodId &&
        c.length === line.length &&
        c.width === line.width &&
        c.height === line.height &&
        c.style === line.style);
    if (same) {
        same.quantity += line.quantity;
        same.linePrice += line.linePrice;
    } else {
        cart.push(line);
    }
    saveCart(cart);
}

function cartCount() {
    return getCart().reduce((n, c) => n + c.quantity, 0);
}
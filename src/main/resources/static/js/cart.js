// cart.js

async function loadCart() {
    const user = getUser();
    if (!user || !user.id) {
        alert("Login required");
        window.location.href = "/login";
        return;
    }

    const res = await fetch(`/api/cart/load/${user.id}`);
    if (!res.ok) {
        alert("Cart could not be loaded");
        return;
    }

    const data = await res.json();
    const cartContainer = document.querySelector(".cart-container");

    cartContainer.innerHTML = `<h3 class="mycart">My Cart</h3>`;

    data.products.forEach(product => {
        cartContainer.insertAdjacentHTML("beforeend", `
            <div class="product-container">
                <input type="hidden" class="pid" value="${product.productId}">
                <button class="product-action-btn">
                    <i class="fa-solid fa-trash-can"></i>
                </button>

                <div class="product-image">
                    <img src="/uploads/${product.picture}">
                </div>

                <div class="product-info">
                    <h3>${product.name}</h3>
                    <p>${product.description}</p>
                    <p>${product.quantity} adet</p>
                    <p>${product.price} €</p>
                </div>
            </div>
        `);
    });

    cartContainer.insertAdjacentHTML("beforeend", `
        <p class="total">TOTAL: ${data.totalPrice} €</p>
    `);

    document.querySelectorAll(".product-action-btn").forEach(btn => {
        btn.addEventListener("click", async () => {
            const pid = btn.closest(".product-container").querySelector(".pid").value;

            await fetch("/api/cart/remove", {
                method: "DELETE",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    userId: user.id,
                    productId: pid
                })
            });

            loadCart();
        });
    });
}

// 🔥 BUY BUTONU → ADDRESS SAYFASINA GÖNDERİR
document.querySelector(".buy-button").addEventListener("click", () => {
    window.location.href = "/addAddress";
});

loadCart();

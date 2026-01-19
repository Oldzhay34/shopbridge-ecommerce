document.addEventListener("DOMContentLoaded", () => {
    loadAddresses();
});

/* -------------------------------
   LOAD ADDRESSES
-------------------------------- */
async function loadAddresses() {
    const user = getUser();
    if (!user) return;

    const res = await fetch(`/api/addresses/buyer/${user.id}`);
    const addresses = await res.json();

    const select = document.getElementById("saved-addresses");
    select.innerHTML = `<option value="">Choose</option>`;

    addresses.forEach(a => {
        const opt = document.createElement("option");
        opt.value = a.id;
        opt.textContent = `${a.country}, ${a.province}, ${a.street} ${a.houseNumber}`;
        select.appendChild(opt);
    });
}

/* -------------------------------
   BUY / CHECKOUT (TEK YER)
-------------------------------- */
document.querySelector(".buy-form").addEventListener("submit", async e => {
    e.preventDefault();

    const user = getUser();
    if (!user || !user.id) {
        alert("Login required");
        window.location.href = "/login";
        return;
    }

    const addressId = document.getElementById("saved-addresses").value;
    if (!addressId) {
        alert("Please select an address");
        return;
    }

    const resp = await fetch(`/api/cart/checkout/${user.id}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ addressId: Number(addressId) })
    });

    if (!resp.ok) {
        alert("Order could not be created");
        return;
    }

    alert("Order created successfully");
    window.location.href = "/orders";
});

const DELIVERY_STATUSES = [
    "PENDING",
    "SHIPPED",
    "IN_TRANSIT",
    "DELIVERED",
    "RETURNED",
    "CANCELLED"
];

async function loadOrders() {
    const main = document.getElementById("main");
    main.innerHTML = "<p>Loading...</p>";

    const res = await fetch("/api/admin/orders");
    if (!res.ok) {
        main.innerHTML = "<p>Siparişler yüklenemedi</p>";
        return;
    }

    const data = await res.json();
    main.innerHTML = "";

    if (!data || data.length === 0) {
        main.innerHTML = "<p>Henüz sipariş yok</p>";
        return;
    }

    data.forEach(order => {
        const productsHTML = (order.products || []).map(p => `
      <div class="product-item">
        <img src="/uploads/${p.picture || ""}" class="product-img">
        <div>
          <div class="product-name">${p.name}</div>
          <div class="product-qty">Adet: ${p.quantity}</div>
        </div>
      </div>
    `).join("");

        const options = DELIVERY_STATUSES.map(s =>
            `<option value="${s}" ${s === order.deliveryStatus ? "selected" : ""}>${s}</option>`
        ).join("");

        main.innerHTML += `
      <div class="order-box">
        <h3>Sipariş #${order.orderId}</h3>

        <p><b>Order Status:</b> ${order.status}</p>
        <p><b>Delivery Status:</b> ${order.deliveryStatus || "PENDING"}</p>
        <p><b>Courier:</b> ${order.courierCompany || "DHL-Home Global"}</p>
        <p><b>Estimated:</b> ${order.estimatedDelivery || "3-5 days"}</p>
        <p><b>Adres:</b> ${order.address || "-"}</p>

        <div style="margin:10px 0;">
          <select id="ds-${order.orderId}">
            ${options}
          </select>
          <button onclick="saveDeliveryStatus(${order.orderId})">Kaydet</button>
        </div>

        ${productsHTML}
      </div>
    `;
    });
}

async function saveDeliveryStatus(orderId) {
    const status = document.getElementById(`ds-${orderId}`).value;

    let resp = await fetch(
        `/api/ship/updateStatus/${orderId}?status=${encodeURIComponent(status)}`,
        { method: "PUT" }
    );

    if (!resp.ok) {
        resp = await fetch(
            `/api/ship/create/${orderId}?status=${encodeURIComponent(status)}`,
            { method: "POST" }
        );
    }

    if (resp.ok) {
        alert("delivey status updated✅");
        loadOrders();
    } else {
        alert("update unsucssed ❌");
    }
}

document.addEventListener("DOMContentLoaded", loadOrders);

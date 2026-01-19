document.addEventListener("DOMContentLoaded", loadOrders);

async function loadOrders() {
    const user = getUser();
    if (!user) return;

    const buyerId = user.id;
    const res = await fetch(`/api/buyer/order/buyer/${buyerId}`);
    const orders = await res.json();

    const container = document.getElementById("orders-container");
    container.innerHTML = "";

    orders.forEach(order => {

        // 🔥 RETURN KONTROLÜ
        const isReturned = order.status === "RETURN";

        const productsHtml = (order.orderProducts || []).map(op => `
            <div class="product-row">
                <div class="product-meta">
                    <div>${op.product?.name || "-"}</div>
                    <small>x${op.quantity}</small>
                </div>
            </div>
        `).join("");

        container.insertAdjacentHTML("beforeend", `
            <div class="order-card">

                <!-- HEADER -->
                <div class="order-header"
                     onclick="toggleOrder(${order.id})">
                    <h3>Order #${order.id}</h3>
                    <span class="order-status">
                        ${isReturned ? "RETURNED" : order.status}
                    </span>
                </div>

                <!-- BODY -->
                <div class="order-body"
                     id="order-body-${order.id}"
                     style="display:none;">

                    ${productsHtml}

                    <div class="order-footer">
                        <b>Total:</b> ${order.totalPrice ?? 0} ₺

                        ${
            isReturned
                ? `<span class="return-label">RETURNED</span>`
                : `<button class="return-btn"
                                        onclick="event.stopPropagation(); goReturn(${order.id})">
                                        Return
                                   </button>`
        }
                    </div>
                </div>
            </div>
        `);
    });
}

/* 🔽 ORDER AÇ / KAPA */
function toggleOrder(orderId) {
    const el = document.getElementById(`order-body-${orderId}`);
    if (!el) return;

    el.style.display =
        el.style.display === "none" ? "block" : "none";
}

/* 🔴 RETURN */
function goReturn(orderId) {
    window.location.href = `/return?orderId=${orderId}`;
}

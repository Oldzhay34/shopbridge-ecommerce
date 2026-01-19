const params = new URLSearchParams(window.location.search);
const orderId = params.get("orderId");

document.querySelector(".return-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const user = getUser();
    if (!user) {
        alert("Please login!");
        window.location.href = "/login";
        return;
    }

    if (!orderId) {
        alert("Eksik sipariş bilgisi");
        return;
    }

    const reason =
        document.getElementById("reason").value.trim() || "no reason";

    // 🔥 DOĞRU ENDPOINT
    const resp = await fetch("/api/returns/create", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            userId: user.id,
            orderId: Number(orderId),
            returnReason: reason
        })
    });

    if (resp.ok) {
        alert("Return request sent!");
        window.location.href = "/orders";
    } else {
        const msg = await resp.text();
        alert(msg || "Return request already exists");
    }

});

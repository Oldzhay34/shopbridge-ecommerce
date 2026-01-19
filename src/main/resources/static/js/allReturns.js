async function loadReturns() {
    const main = document.getElementById("main");
    main.innerHTML = "<p>Loading...</p>";

    try {
        const res = await fetch("/api/admin/returns");
        if (!res.ok) throw new Error();

        const data = await res.json();
        main.innerHTML = "";

        if (data.length === 0) {
            main.innerHTML = "<p>Hiç iade yok</p>";
            return;
        }

        data.forEach(ret => {
            main.innerHTML += `
                <div class="return-box">
                    <h3>Return #${ret.id}</h3>
                    <p><b>Buyer:</b> ${ret.buyerName} (${ret.buyerEmail})</p>
                    <p><b>Order ID:</b> ${ret.orderId ?? "-"}</p>
                    <p><b>Product:</b> ${ret.productName ?? "-"}</p>
                    <p><b>Reason:</b> ${ret.reason}</p>
                    <p><b>Status:</b> ${ret.status}</p>

                    ${ret.productPicture ? `
                        <img src="/uploads/${ret.productPicture}" class="product-img"/>
                    ` : ""}
                </div>
            `;
        });

    } catch {
        main.innerHTML = "<p style='color:red'>İadeler yüklenemedi</p>";
    }
}

document.addEventListener("DOMContentLoaded", loadReturns);

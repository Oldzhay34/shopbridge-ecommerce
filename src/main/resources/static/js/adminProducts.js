document.addEventListener("DOMContentLoaded", loadAdminProducts);

async function loadAdminProducts() {
    const user = JSON.parse(localStorage.getItem("user"));
    if (!user || user.role !== "admin") {
        window.location.href = "/login";
        return;
    }

    const res = await fetch("/api/admin/products");
    if (!res.ok) {
        alert("Ürünler alınamadı");
        return;
    }

    const products = await res.json();
    const container = document.getElementById("products");
    container.innerHTML = "";

    products.forEach(p => {
        container.insertAdjacentHTML("beforeend", `
            <div class="product-card ${p.storeSituation === 'PASSIVE' ? 'passive' : ''}">
                
                <img class="product-img"
                     src="/uploads/${p.picture || 'placeholder.png'}">

                <div class="product-info">
                    <h3>${p.name}</h3>
                    <p class="price">${p.price} €</p>
                    <span class="status ${p.storeSituation.toLowerCase()}">
                        ${p.storeSituation}
                    </span>
                </div>

                <div class="actions">
                    <button class="update" data-id="${p.id}">
                        Update
                    </button>
                    <button class="delete" data-id="${p.id}">
                        Delete
                    </button>
                </div>
            </div>
        `);
    });

    bindActionButtons();
}

/* 🔥 BUTON EVENTLERİ */
function bindActionButtons() {

    document.querySelectorAll(".update").forEach(btn => {
        btn.addEventListener("click", e => {
            e.stopPropagation();
            const id = btn.dataset.id;
            editProduct(id);
        });
    });

    document.querySelectorAll(".delete").forEach(btn => {
        btn.addEventListener("click", e => {
            e.stopPropagation();
            const id = btn.dataset.id;
            deleteProduct(id);
        });
    });
}

/* 🔧 UPDATE */
function editProduct(id) {
    window.location.href = `/addProduct?id=${id}`;
}

/* 🔥 DELETE (PASSIVE YAPAR) */
async function deleteProduct(id) {
    if (!confirm("Bu ürünü silmek / pasif yapmak istiyor musunuz?")) return;

    const res = await fetch(`/api/admin/products/${id}`, {
        method: "DELETE"
    });

    if (res.status === 409) {
        alert(await res.text());
        return;
    }

    if (!res.ok) {
        alert("Silme hatası");
        return;
    }

    alert("Ürün pasif yapıldı / silindi ✅");
    loadAdminProducts();
}

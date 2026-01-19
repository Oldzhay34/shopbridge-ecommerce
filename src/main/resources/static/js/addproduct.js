const params = new URLSearchParams(window.location.search);
const productId = params.get("id");
const productForm = document.getElementById("productForm");

document.addEventListener("DOMContentLoaded", async () => {
    if (!productId) return;

    const res = await fetch(`/api/admin/products/${productId}`);
    if (!res.ok) {
        alert("Ürün yüklenemedi");
        return;
    }

    const p = await res.json();
    document.getElementById("name").value = p.name || "";
    document.getElementById("description").value = p.description || "";
    document.getElementById("price").value = p.price ?? 0;
    document.getElementById("stock").value = p.stock ?? 0;
    document.getElementById("category").value = p.category || "";
});

productForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const formData = new FormData(productForm);

    const url = productId
        ? `/api/admin/products/${productId}`
        : `/api/admin/products`;

    const method = productId ? "PUT" : "POST";

    const res = await fetch(url, {
        method,
        body: formData
    });

    if (!res.ok) {
        const msg = await res.text().catch(() => "");
        alert("Kaydetme hatası" + (msg ? `: ${msg}` : ""));
        return;
    }

    alert(productId ? "Ürün güncellendi ✅" : "Ürün eklendi ✅");
    window.location.href = "/adminProducts";
});

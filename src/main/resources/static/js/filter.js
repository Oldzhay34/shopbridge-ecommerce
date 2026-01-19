const params = new URLSearchParams(window.location.search);

/* DEFAULTS */
function setFilterDefaults() {
    document.getElementById("sortPrice").value = params.get("sort") ?? "";
    document.getElementById("minPrice").value = params.get("minPrice") ?? "";
    document.getElementById("maxPrice").value = params.get("maxPrice") ?? "";
    document.getElementById("category").dataset.selectedValue =
        params.get("category") ?? "";
}

/* KATEGORİLER (SADECE ACTIVE) */
async function loadCategories() {
    const select = document.getElementById("category");
    const selected = select.dataset.selectedValue;

    const res = await fetch("/api/buyer/goods/categories");
    const data = await res.json();

    select.innerHTML = `<option value="">Choose</option>`;
    data.forEach(cat => {
        const opt = document.createElement("option");
        opt.value = cat;
        opt.textContent = cat;
        if (selected === cat) opt.selected = true;
        select.appendChild(opt);
    });
}

async function loadProducts() {
    const q = new URLSearchParams();

    const min = params.get("minPrice");
    const max = params.get("maxPrice");
    const category = params.get("category");
    const sort = params.get("sort");

    if (min) q.set("min", min);
    if (max) q.set("max", max);
    if (category) q.set("category", category);
    if (sort) q.set("sort", sort);

    const res = await fetch(`/api/buyer/goods/filter?${q.toString()}`);
    const products = await res.json();

    const container = document.querySelector(".products-container");
    container.innerHTML = "";

    if (!products || products.length === 0) {
        container.innerHTML = "<p>No products found</p>";
        return;
    }

    products.forEach(p => {
        const div = document.createElement("div");
        div.className = "product-container";

        div.innerHTML = `
          <div class="product-image">
            <img src="/uploads/${p.picture || ''}">
          </div>
          <div class="product-info">
            <h3>${p.name}</h3>
            <p>${p.price}€</p>
          </div>
        `;

        div.onclick = () => {
            window.location.href = "/product/" + p.id;
        };

        container.appendChild(div);
    });
}


document.getElementById("filterForm").addEventListener("submit", e => {
    e.preventDefault();
    window.location.search = new URLSearchParams(new FormData(e.target));
});

setFilterDefaults();
loadCategories();
loadProducts();

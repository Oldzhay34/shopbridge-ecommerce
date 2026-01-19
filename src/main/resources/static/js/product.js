async function loadDetails() {
  const pid = window.location.pathname.split("/").pop();

  const res = await fetch(`/api/buyer/goods/${pid}`);

  if (!res.ok) {
    alert("Bu ürün artık satışta değil.");
    window.location.href = "/filter";
    return;
  }

  const goods = await res.json();

  document.getElementById("product-info").innerHTML = `
        <h1>${goods.name}</h1>
        <p>${goods.description}</p>
        <p>Category: ${goods.category}</p>
        <p>Stock: ${goods.stock}</p>
    `;

  document.getElementById("product-media").innerHTML = `
        <img src="/uploads/${goods.picture}">
        <p>${goods.price} €</p>
    `;
}

loadDetails();

document.getElementById("add-to-cart").addEventListener("click", async () => {
  const user = getUser();
  if (!user) {
    alert("Lütfen giriş yapın");
    window.location.href = "/login";
    return;
  }

  const pid = window.location.pathname.split("/").pop();

  try {
    const res = await fetch("/api/cart/add", {
      method: "POST",
      headers: {
        "Content-Type": "application/json"
      },
      body: JSON.stringify({
        userId: user.id || user.userId, // login response'a göre
        productId: pid
      })
    });

    if (!res.ok) {
      alert("Sepete eklenemedi");
      return;
    }

    alert("Ürün sepete eklendi 🛒");
  } catch (err) {
    console.error(err);
    alert("Bir hata oluştu");
  }
});


/* ================= ROLE → PAGE MAP ================= */

const ROLE_PAGES = {
  buyer: [
    "/filter",
    "/orders",
    "/cart",
    "/profile",
    "/return",
    "/product",
    "/addAddress",   // 🔥 EKLENDİ
    "/buy"           // 🔥 EKLENDİ
  ],
  admin: [
    "/addProduct",
    "/adminProducts",
    "/allOrders",
    "/allReturns",
    "/profile"
  ]
};

/* ================= STORAGE ================= */

function getToken() {
  return localStorage.getItem("token");
}

function getUser() {
  const u = localStorage.getItem("user");
  return u ? JSON.parse(u) : null;
}

/* ================= LOGOUT ================= */

function logout() {
  localStorage.removeItem("token");
  localStorage.removeItem("user");
  window.location.href = "/login";
}

/* ================= PAGE GUARD ================= */

function protectPage() {
  const token = getToken();
  const user = getUser();
  const path = window.location.pathname;

  if (path === "/login" || path === "/register") return;

  if (!token || !user) {
    window.location.href = "/login";
    return;
  }

  const allowedPages = ROLE_PAGES[user.role] || [];

  const allowed = allowedPages.some(p =>
      path === p || path.startsWith(p + "/")
  );

  if (!allowed) {
    alert("Bu sayfaya erişim yetkiniz yok!");
    window.location.href =
        user.role === "buyer" ? "/filter" : "/adminProducts";
  }
}

/* ================= UI ROLE ================= */

function hide(id) {
  const el = document.getElementById(id);
  if (el) el.style.display = "none";
}

function applyRoleUI() {
  const user = getUser();
  if (!user) return;

  if (user.role === "buyer") {
    hide("addProduct");
    hide("allOrders");
    hide("allReturns");
    hide("stock-inc");
    hide("stock-dec");
  }

  if (user.role === "admin") {
    hide("cart");
    hide("orders");
  }
}

/* ================= LOGO CLICK ================= */

function bindLogo() {
  const logo = document.getElementById("logoLink");
  if (!logo) return;

  logo.addEventListener("click", (e) => {
    e.preventDefault();
    const user = getUser();
    if (!user) {
      window.location.href = "/login";
    } else if (user.role === "buyer") {
      window.location.href = "/filter";
    } else {
      window.location.href = "/adminProducts";
    }
  });
}

/* ================= INIT ================= */

document.addEventListener("DOMContentLoaded", () => {
  protectPage();
  applyRoleUI();
  bindLogo();

  document.querySelectorAll('a[href="/logout"]').forEach(link => {
    link.addEventListener("click", e => {
      e.preventDefault();
      logout();
    });
  });
});

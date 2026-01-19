console.log("SCRIPT.JS LOADED");

// ===============================
// FORM TOGGLE
// ===============================
function toggleForm(type) {
    const loginForm = document.getElementById("loginForm");
    const registerForm = document.getElementById("registerForm");

    if (type === "register") {
        loginForm.classList.add("hidden");
        registerForm.classList.remove("hidden");
    } else {
        registerForm.classList.add("hidden");
        loginForm.classList.remove("hidden");
    }
}
window.toggleForm = toggleForm;

// ===============================
// REGISTER
// ===============================
async function register() {

    const data = {
        name: document.getElementById("regUsername").value,
        email: document.getElementById("regEmail").value,
        password: document.getElementById("regPassword").value,
        role: "buyer"
    };

    const resp = await fetch("/api/buyer/account/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    if (!resp.ok) {
        alert("Registration failed!");
        return;
    }

    alert("Registration successful!");
    toggleForm("login");
}
window.register = register;

// ===============================
// LOGIN
// ===============================
async function login() {

    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;

    const roleSelect = document.getElementById("roleSelect");
    const role = roleSelect ? roleSelect.value : "buyer";

    console.log("LOGIN ROLE =", role); // 🔥 BUNU GÖRMELİSİN

    const url =
        role === "admin"
            ? "/api/admin/login"
            : "/api/buyer/account/login";

    console.log("LOGIN URL =", url); // 🔥 BUNU DA GÖRMELİSİN

    const resp = await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    });

    if (!resp.ok) {
        alert("Login failed!");
        return;
    }

    const user = await resp.json();

    localStorage.setItem("user", JSON.stringify(user));
    localStorage.setItem("token", "LOGGED_IN");

    if (user.role === "admin") {
        window.location.href = "/adminProducts";
    } else {
        window.location.href = "/filter";
    }
}

window.login = async function () {

    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;
    const role = document.getElementById("roleSelect").value;

    alert("ROLE = " + role);

    const url =
        role === "admin"
            ? "/api/admin/login"
            : "/api/buyer/account/login";

    alert("URL = " + url);

    const resp = await fetch(url, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    });

    if (!resp.ok) {
        alert("Login failed");
        return;
    }

    const user = await resp.json();

    localStorage.setItem("user", JSON.stringify(user));
    localStorage.setItem("token", "LOGGED_IN");

    window.location.href =
        user.role === "admin" ? "/adminProducts" : "/filter";
};

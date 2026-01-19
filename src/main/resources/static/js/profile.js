document.addEventListener("DOMContentLoaded", loadProfile);

const form = document.getElementById("profileForm");

async function loadProfile() {
    const user = JSON.parse(localStorage.getItem("user"));
    if (!user || !user.id) {
        window.location.href = "/login";
        return;
    }

    const resp = await fetch(`/api/buyer/account/${user.id}/profile`);
    if (!resp.ok) {
        alert("Profil bilgileri yüklenemedi");
        return;
    }

    const profile = await resp.json();

    document.getElementById("fullName").value = profile.name ?? "";
    document.getElementById("email").value = profile.email ?? "";
    document.getElementById("birthday").value = profile.birthday ?? "";
    document.getElementById("sex").value = profile.sex ?? "M";
}

/* 🔥 UPDATE */
form.addEventListener("submit", async (e) => {
    e.preventDefault(); // 🔴 EN KRİTİK SATIR

    const user = JSON.parse(localStorage.getItem("user"));
    if (!user || !user.id) {
        window.location.href = "/login";
        return;
    }

    const payload = {
        userId: user.id,
        fullName: document.getElementById("fullName").value.trim(),
        birthday: document.getElementById("birthday").value,
        sex: document.getElementById("sex").value
    };

    const resp = await fetch("/api/buyer/account/profile", {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    });

    if (!resp.ok) {
        alert("Güncelleme başarısız!");
        return;
    }

    const updated = await resp.json();

    /* 🔥 localStorage SYNC */
    const mergedUser = {
        ...user,
        name: updated.name,
        birthday: updated.birthday,
        sex: updated.sex
    };

    localStorage.setItem("user", JSON.stringify(mergedUser));

    alert("Profil başarıyla güncellendi ✅");
});

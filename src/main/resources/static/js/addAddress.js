// addAddress.js

document.getElementById("addressForm").addEventListener("submit", async e => {
    e.preventDefault();

    const user = getUser();
    if (!user || !user.id) {
        alert("Login required");
        return;
    }

    const data = {
        country: country.value,
        province: province.value,
        district: district.value,
        neighborhood: neighborhood.value,
        street: street.value,
        houseNumber: houseNumber.value,
        apartmentNumber: apartmentNumber.value,
        buyerId: user.id
    };

    for (let k in data) {
        if (!data[k]) {
            alert("All fields are required");
            return;
        }
    }

    const res = await fetch("/api/addresses", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data)
    });

    if (!res.ok) {
        alert("Address could not be saved");
        return;
    }

    alert("Address saved successfully");

    // 🔥 ADRESTEN SONRA BUY / PAYMENT EKRANI
    window.location.href = "/buy";
});

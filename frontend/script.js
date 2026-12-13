
const loginSection = document.getElementById("loginSection");
const bookingSection = document.getElementById("bookingSection");
const successSection = document.getElementById("successSection");
const adminSection = document.getElementById("adminSection");

const loginForm = document.getElementById("loginForm");
const bookingForm = document.getElementById("bookingForm");
const menuItem = document.getElementById("menuItem");
const price = document.getElementById("price");
const quantity = document.getElementById("quantity");

let menu = [
    { name: "Veg Burger", category: "Starter", price: 120 },
    { name: "Pizza", category: "Main Course", price: 250 },
    { name: "Biryani", category: "Main Course", price: 180 },
    { name: "Ice Cream", category: "Dessert", price: 80 }
];

function showSection(section) {
    [loginSection, bookingSection, successSection, adminSection]
        .forEach(item => item.classList.add("hidden"));

    section.classList.remove("hidden");
}

loginForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value;
    const confirmPassword =
        document.getElementById("confirmPassword").value;

    if (username.length < 3 || password.length < 6) {
        alert("Use a username of at least 3 characters and a password of at least 6 characters.");
        return;
    }

    if (password !== confirmPassword) {
        alert("Passwords do not match!");
        return;
    }

    alert("Welcome, " + username + "!");
    showSection(bookingSection);
    renderMenu();
});

function updatePrice() {
    const item = menu.find(item => item.name === menuItem.value);
    price.value = item ? item.price : "";
}

menuItem.addEventListener("change", updatePrice);
quantity.addEventListener("input", updatePrice);

bookingForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const item = menu.find(item => item.name === menuItem.value);
    const count = Number(quantity.value);

    if (!item || !Number.isInteger(count) || count < 1) {
        alert("Please select a menu item and valid quantity.");
        return;
    }

    const customer = document.getElementById("customerName").value.trim();
    const total = item.price * count;

    document.getElementById("successMessage").textContent =
        `Thank you, ${customer}! Your ${count} x ${item.name} order is booked. Total: ₹${total}.`;

    showSection(successSection);
});

document.getElementById("newOrder").addEventListener("click", () => {
    bookingForm.reset();
    price.value = "";
    showSection(bookingSection);
});

document.getElementById("logout").addEventListener("click", () => {
    loginForm.reset();
    bookingForm.reset();
    showSection(loginSection);
});

function renderMenu() {
    const list = document.getElementById("menuList");
    list.replaceChildren();

    menu.forEach((item, index) => {
        const row = document.createElement("div");
        row.className = "menu-row";

        const details = document.createElement("p");
        details.textContent =
            `${item.name} | ${item.category} | ₹${item.price}`;
        row.appendChild(details);

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.addEventListener("click", () => {
            const name = prompt("Item name:", item.name);
            if (name === null) return;

            const category = prompt("Category:", item.category);
            if (category === null) return;

            const newPrice = prompt("Price:", item.price);
            if (newPrice === null) return;

            const parsedPrice = Number(newPrice);
            if (!name.trim() || !category.trim() ||
                !Number.isFinite(parsedPrice) || parsedPrice <= 0) {
                alert("Enter a valid name, category and price.");
                return;
            }

            menu[index] = {
                name: name.trim(),
                category: category.trim(),
                price: parsedPrice
            };

            refreshMenuOptions();
            renderMenu();
        });
        row.appendChild(editButton);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "secondary";
        deleteButton.addEventListener("click", () => {
            if (confirm(`Delete ${item.name}?`)) {
                menu.splice(index, 1);
                refreshMenuOptions();
                renderMenu();
            }
        });
        row.appendChild(deleteButton);

        list.appendChild(row);
    });
}

function refreshMenuOptions() {
    const selected = menuItem.value;
    menuItem.replaceChildren(new Option("Select Menu Item", ""));

    menu.forEach(item => {
        const option = new Option(
            `${item.name} - ₹${item.price}`, item.name
        );
        menuItem.add(option);
    });

    if (menu.some(item => item.name === selected)) {
        menuItem.value = selected;
    }

    updatePrice();
}

document.getElementById("addMenuForm").addEventListener("submit", function (event) {
    event.preventDefault();

    const name = document.getElementById("newItemName").value.trim();
    const category = document.getElementById("newItemCategory").value.trim();
    const itemPrice = Number(document.getElementById("newItemPrice").value);

    if (!name || !category || !Number.isFinite(itemPrice) || itemPrice <= 0) {
        alert("Enter a valid item name, category and price.");
        return;
    }

    if (menu.some(item => item.name.toLowerCase() === name.toLowerCase())) {
        alert("This menu item already exists.");
        return;
    }

    menu.push({ name, category, price: itemPrice });
    this.reset();
    refreshMenuOptions();
    renderMenu();
});

showSection(loginSection);

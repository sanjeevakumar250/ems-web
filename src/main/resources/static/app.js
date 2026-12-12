// ===== 1. Find elements (all at the top) =====
const employeeTable = document.getElementById("employeeTable");
const messageBox = document.getElementById("message");
const typeSelect = document.getElementById("type");
const managerFields = document.getElementById("managerFields");
const developerFields = document.getElementById("developerFields");

// ===== 2. Helper functions =====
function showMessage(text, type) {
    messageBox.textContent = text;
    messageBox.className = type;
    setTimeout(function () {
        messageBox.className = "";
    }, 4000);
}

// Stops names like <script> from running as code (XSS safety)
function safe(value) {
    const div = document.createElement("div");
    div.textContent = value;
    return div.innerHTML;
}

function clearForm() {
    ["id", "name", "salary", "email", "phone", "joiningDate",
     "teamSize", "language", "overtimeHours"].forEach(function (fieldId) {
        document.getElementById(fieldId).value = "";
    });
}

// ===== 3. Show employees in the table =====
function showEmployees(employees) {
    employeeTable.innerHTML = "";

    if (employees.length === 0) {
        employeeTable.innerHTML = "<tr><td colspan='9'>No employees found.</td></tr>";
        return;
    }

    employees.forEach(function (emp) {
        const type = emp.teamSize !== undefined ? "Manager" : "Developer";

        const row = `
            <tr>
                <td>${emp.id}</td>
                <td>${safe(emp.name)}</td>
                <td>${type}</td>
                <td>${emp.department}</td>
                <td>${safe(emp.email)}</td>
                <td>${emp.phone}</td>
                <td>${emp.joiningDate}</td>
                <td>${emp.totalSalary}</td>
                <td><button class="delete-btn" onclick="deleteEmployee(${emp.id})">Delete</button></td>
            </tr>
        `;
        employeeTable.innerHTML += row;
    });
}

// ===== 4. Load all employees =====
async function loadEmployees() {
    try {
        const response = await fetch("/api/employees");
        const employees = await response.json();
        showEmployees(employees);
    } catch (error) {
        showMessage("Cannot reach the server. Is Spring Boot running?", "error");
    }
}

// ===== 5. Delete =====
async function deleteEmployee(id) {
    if (!confirm("Delete employee " + id + "?")) {
        return;
    }

    try {
        const response = await fetch("/api/employees/" + id, { method: "DELETE" });
        const data = await response.json();

        if (response.ok) {
            showMessage(data.message, "success");
            loadEmployees();
        } else {
            showMessage(data.error, "error");
        }
    } catch (error) {
        showMessage("Cannot reach the server. Is Spring Boot running?", "error");
    }
}

// ===== 6. Search and Show All =====
document.getElementById("searchBtn").addEventListener("click", async function () {
    const id = document.getElementById("searchId").value;

    if (id === "") {
        showMessage("Please enter an ID", "error");
        return;
    }

    try {
        const response = await fetch("/api/employees/" + id);
        const data = await response.json();

        if (response.ok) {
            showEmployees([data]);
        } else {
            showMessage(data.error, "error");
        }
    } catch (error) {
        showMessage("Cannot reach the server. Is Spring Boot running?", "error");
    }
});

document.getElementById("showAllBtn").addEventListener("click", function () {
    document.getElementById("searchId").value = "";
    loadEmployees();
});

// ===== 7. Switch Manager / Developer fields =====
typeSelect.addEventListener("change", function () {
    if (typeSelect.value === "manager") {
        managerFields.classList.remove("hidden");
        developerFields.classList.add("hidden");
    } else {
        managerFields.classList.add("hidden");
        developerFields.classList.remove("hidden");
    }
});

// ===== 8. Add employee =====
document.getElementById("addBtn").addEventListener("click", async function () {
    const type = typeSelect.value;

    const employee = {
        id: Number(document.getElementById("id").value),
        name: document.getElementById("name").value,
        salary: Number(document.getElementById("salary").value),
        email: document.getElementById("email").value,
        phone: document.getElementById("phone").value,
        joiningDate: document.getElementById("joiningDate").value
    };

    if (type === "manager") {
        employee.department = document.getElementById("department").value;
        employee.teamSize = Number(document.getElementById("teamSize").value);
    } else {
        employee.language = document.getElementById("language").value;
        employee.overtimeHours = Number(document.getElementById("overtimeHours").value);
    }

    try {
        const response = await fetch("/api/employees/" + type, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(employee)
        });
        const data = await response.json();

        if (response.ok) {
            showMessage(type + " added successfully", "success");
            clearForm();
            loadEmployees();
        } else {
            showMessage(Object.values(data).join(", "), "error");
        }
    } catch (error) {
        showMessage("Cannot reach the server. Is Spring Boot running?", "error");
    }
});

// ===== 9. Start: load the table when the page opens =====
loadEmployees();
const API_URL = "/api/integrantes";

const form = document.getElementById("member-form");
const memberIdInput = document.getElementById("member-id");
const formTitle = document.getElementById("form-title");
const submitButton = document.getElementById("submit-button");
const cancelEditButton = document.getElementById("cancel-edit");
const memberCount = document.getElementById("member-count");
const memberList = document.getElementById("member-list");
const message = document.getElementById("message");
const apiStatus = document.getElementById("api-status");
const refreshButton = document.getElementById("refresh-button");
const statusDot = document.querySelector(".status-dot");

const fields = [
    "nombre",
    "apellido",
    "fechaNacimiento",
    "signoZod",
    "telefono",
    "direccion",
    "parentesco",
    "sexo",
    "nacionalidad",
    "foto"
];

document.addEventListener("DOMContentLoaded", () => {
    form.addEventListener("submit", handleSubmit);
    cancelEditButton.addEventListener("click", resetForm);
    refreshButton.addEventListener("click", loadMembers);
    loadMembers();
});

async function loadMembers() {
    setMessage("Cargando integrantes...");

    try {
        const response = await fetch(API_URL);
        if (!response.ok) {
            throw new Error("No se pudo obtener la lista.");
        }

        const members = await response.json();
        updateStatus(true);
        renderMembers(members);
        memberCount.textContent = `${members.length} integrante${members.length === 1 ? "" : "s"}`;
        setMessage(members.length ? "Lista actualizada." : "No hay integrantes registrados todavia.");
    } catch (error) {
        updateStatus(false);
        memberList.innerHTML = "";
        memberCount.textContent = "0 integrantes";
        setMessage("No fue posible conectar con el backend.");
    }
}

async function handleSubmit(event) {
    event.preventDefault();

    const payload = buildPayload();
    const isEditing = Boolean(memberIdInput.value);
    const url = isEditing ? `${API_URL}/${memberIdInput.value}` : API_URL;
    const method = isEditing ? "PUT" : "POST";

    setMessage(isEditing ? "Actualizando integrante..." : "Guardando integrante...");

    try {
        const response = await fetch(url, {
            method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(payload)
        });

        if (!response.ok) {
            throw new Error("La API rechazo la solicitud.");
        }

        resetForm();
        await loadMembers();
        setMessage(isEditing ? "Integrante actualizado." : "Integrante registrado.");
    } catch (error) {
        setMessage("Hubo un problema al guardar el integrante.");
    }
}

function buildPayload() {
    return fields.reduce((payload, field) => {
        const value = document.getElementById(field).value.trim();
        payload[field] = value === "" ? null : value;
        return payload;
    }, {});
}

function renderMembers(members) {
    if (!members.length) {
        memberList.innerHTML = "<p class=\"member-meta\">Aun no hay datos para mostrar.</p>";
        return;
    }

    memberList.innerHTML = members.map((member) => `
        <article class="member-card">
            <h3>${escapeHtml(member.nombre)} ${escapeHtml(member.apellido)}</h3>
            <p class="member-meta">
                <strong>ID:</strong> ${member.id ?? "-"}<br>
                <strong>Fecha:</strong> ${escapeHtml(member.fechaNacimiento ?? "-")}<br>
                <strong>Signo:</strong> ${escapeHtml(member.signoZod ?? "-")}<br>
                <strong>Parentesco:</strong> ${escapeHtml(member.parentesco ?? "-")}<br>
                <strong>Sexo:</strong> ${escapeHtml(member.sexo ?? "-")}<br>
                <strong>Telefono:</strong> ${escapeHtml(member.telefono ?? "-")}<br>
                <strong>Nacionalidad:</strong> ${escapeHtml(member.nacionalidad ?? "-")}<br>
                <strong>Direccion:</strong> ${escapeHtml(member.direccion ?? "-")}<br>
                <strong>Foto:</strong> ${escapeHtml(member.foto ?? "-")}
            </p>
            <div class="member-actions">
                <button class="ghost-button" type="button" data-action="edit" data-id="${member.id}">Editar</button>
                <button class="ghost-button" type="button" data-action="delete" data-id="${member.id}">Eliminar</button>
            </div>
        </article>
    `).join("");

    memberList.querySelectorAll("[data-action='edit']").forEach((button) => {
        button.addEventListener("click", () => editMember(button.dataset.id, members));
    });

    memberList.querySelectorAll("[data-action='delete']").forEach((button) => {
        button.addEventListener("click", () => deleteMember(button.dataset.id));
    });
}

function editMember(id, members) {
    const member = members.find((item) => String(item.id) === String(id));
    if (!member) {
        return;
    }

    memberIdInput.value = member.id ?? "";
    fields.forEach((field) => {
        document.getElementById(field).value = member[field] ?? "";
    });

    formTitle.textContent = `Editando integrante #${member.id}`;
    submitButton.textContent = "Guardar cambios";
    cancelEditButton.classList.remove("hidden");
    setMessage("Modo edicion activado.");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

async function deleteMember(id) {
    if (!window.confirm("¿Quieres eliminar este integrante?")) {
        return;
    }

    setMessage("Eliminando integrante...");

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("No se pudo eliminar.");
        }

        await loadMembers();
        if (memberIdInput.value === String(id)) {
            resetForm();
        }
        setMessage("Integrante eliminado.");
    } catch (error) {
        setMessage("No fue posible eliminar el integrante.");
    }
}

function resetForm() {
    form.reset();
    memberIdInput.value = "";
    formTitle.textContent = "Nuevo integrante";
    submitButton.textContent = "Guardar integrante";
    cancelEditButton.classList.add("hidden");
}

function updateStatus(online) {
    apiStatus.textContent = online ? "Conectada" : "Sin conexion";
    statusDot.classList.toggle("online", online);
}

function setMessage(text) {
    message.textContent = text;
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll("\"", "&quot;")
        .replaceAll("'", "&#39;");
}

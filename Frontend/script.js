/*
 * File Name        : script.js
 * Description      : Client-side Fetch API integration for Batch Management Portal CRUD operations.
 * Author           : Aditya Salunkhe
 * Input            : Form values (batchId, batchName, batchFees) and user button clicks
 * Output           : HTTP requests to /batches and formatted status/JSON output in #output
 * Algorithm        : Async fetch requests mapped to Add, Display, Search, Update, and Delete actions.
 * Time Complexity  : O(n) for formatting n returned batch records
 * Space Complexity : O(n) for storing parsed JSON response
 */

const API_BASE_URL = window.location.origin === "http://localhost:8080"
    ? "/batches"
    : "http://localhost:8080/batches";

// Create -> POST /batches
async function addBatch() {
    const name = document.getElementById("batchName").value.trim();
    const feesRaw = document.getElementById("batchFees").value;

    if (!name || feesRaw === "") {
        showMessage("Please enter both Batch Name and Batch Fees.");
        return;
    }

    const response = await fetch(API_BASE_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name: name, fees: Number(feesRaw) })
    });

    await showResponse(response);
}

// Read All -> GET /batches
async function getBatches() {
    const response = await fetch(API_BASE_URL);
    await showResponse(response);
}

// Read One -> GET /batches/id/{id}
async function getBatch() {
    const id = document.getElementById("batchId").value.trim();
    if (!id) {
        showMessage("Please enter a Batch ID.");
        return;
    }

    const response = await fetch(`${API_BASE_URL}/id/${encodeURIComponent(id)}`);
    await showResponse(response);
}

// Update -> PUT /batches/id/{id}
async function updateBatch() {
    const id = document.getElementById("batchId").value.trim();
    const name = document.getElementById("batchName").value.trim();
    const feesRaw = document.getElementById("batchFees").value;

    if (!id) {
        showMessage("Please enter a Batch ID.");
        return;
    }

    const batch = {};
    if (name) {
        batch.name = name;
    }
    if (feesRaw !== "") {
        batch.fees = Number(feesRaw);
    }

    const response = await fetch(`${API_BASE_URL}/id/${encodeURIComponent(id)}`, {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(batch)
    });

    await showResponse(response);
}

// Delete -> DELETE /batches/id/{id}
async function deleteBatch() {
    const id = document.getElementById("batchId").value.trim();
    if (!id) {
        showMessage("Please enter a Batch ID.");
        return;
    }

    const response = await fetch(`${API_BASE_URL}/id/${encodeURIComponent(id)}`, {
        method: "DELETE"
    });

    await showResponse(response);
}

async function showResponse(response) {
    const text = await response.text();
    let formatted = "(No Content)";

    if (text) {
        try {
            formatted = JSON.stringify(JSON.parse(text), null, 2);
        } catch {
            formatted = text;
        }
    }

    showMessage(`Status Code : ${response.status}\n\n${formatted}`);
}

function showMessage(message) {
    document.getElementById("output").textContent = message;
}

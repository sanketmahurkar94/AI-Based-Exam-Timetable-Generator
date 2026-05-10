const subjectForm = document.getElementById('subjectForm');
const roomForm = document.getElementById('roomForm');
const generateBtn = document.getElementById('generateBtn');
const clearBtn = document.getElementById('clearBtn');
const message = document.getElementById('message');

const subjectTableBody = document.getElementById('subjectTableBody');
const roomTableBody = document.getElementById('roomTableBody');
const timetableBody = document.getElementById('timetableBody');

subjectForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const payload = {
        subjectCode: document.getElementById('subjectCode').value,
        subjectName: document.getElementById('subjectName').value,
        studentCount: parseInt(document.getElementById('studentCount').value),
        department: document.getElementById('department').value,
        className: document.getElementById('className').value
    };

    const res = await fetch('/api/subjects', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(payload)
    });

    if (res.ok) {
        subjectForm.reset();
        showMessage('Subject added successfully.', false);
        loadSubjects();
    } else {
        showMessage('Failed to add subject.', true);
    }
});

roomForm.addEventListener('submit', async (e) => {
    e.preventDefault();
    const payload = {
        roomNumber: document.getElementById('roomNumber').value,
        capacity: parseInt(document.getElementById('capacity').value)
    };

    const res = await fetch('/api/rooms', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(payload)
    });

    if (res.ok) {
        roomForm.reset();
        showMessage('Room added successfully.', false);
        loadRooms();
    } else {
        showMessage('Failed to add room.', true);
    }
});

generateBtn.addEventListener('click', async () => {
    const res = await fetch('/api/timetable/generate', { method: 'POST' });
    const data = await res.json();

    if (res.ok) {
        showMessage('Timetable generated successfully.', false);
        renderTimetable(data);
    } else {
        showMessage(data.message || 'Failed to generate timetable.', true);
    }
});

clearBtn.addEventListener('click', async () => {
    const res = await fetch('/api/timetable', { method: 'DELETE' });
    if (res.ok) {
        timetableBody.innerHTML = '';
        showMessage('Timetable cleared successfully.', false);
    }
});

async function loadSubjects() {
    const res = await fetch('/api/subjects');
    const subjects = await res.json();
    subjectTableBody.innerHTML = subjects.map(s => `
        <tr>
            <td>${s.subjectCode}</td>
            <td>${s.subjectName}</td>
            <td>${s.studentCount}</td>
            <td>${s.department}</td>
            <td>${s.className}</td>
            <td><button class="small-btn" onclick="deleteSubject(${s.id})">Delete</button></td>
        </tr>
    `).join('');
}

async function loadRooms() {
    const res = await fetch('/api/rooms');
    const rooms = await res.json();
    roomTableBody.innerHTML = rooms.map(r => `
        <tr>
            <td>${r.roomNumber}</td>
            <td>${r.capacity}</td>
            <td><button class="small-btn" onclick="deleteRoom(${r.id})">Delete</button></td>
        </tr>
    `).join('');
}

async function loadTimetable() {
    const res = await fetch('/api/timetable');
    const timetable = await res.json();
    renderTimetable(timetable);
}

function renderTimetable(timetable) {
    timetableBody.innerHTML = timetable.map(t => `
        <tr>
            <td>${t.subjectCode}</td>
            <td>${t.subjectName}</td>
            <td>${t.department}</td>
            <td>${t.className}</td>
            <td>${t.examDate}</td>
            <td>${t.timeSlot}</td>
            <td>${t.roomNumber}</td>
        </tr>
    `).join('');
}

async function deleteSubject(id) {
    const res = await fetch(`/api/subjects/${id}`, { method: 'DELETE' });
    if (res.ok) {
        showMessage('Subject deleted successfully.', false);
        loadSubjects();
    }
}

async function deleteRoom(id) {
    const res = await fetch(`/api/rooms/${id}`, { method: 'DELETE' });
    if (res.ok) {
        showMessage('Room deleted successfully.', false);
        loadRooms();
    }
}

function showMessage(text, isError) {
    message.textContent = text;
    message.style.color = isError ? '#c62828' : '#2e7d32';
}

loadSubjects();
loadRooms();
loadTimetable();

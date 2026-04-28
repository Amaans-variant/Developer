// This configuration uses Google's global servers to help find a path through firewalls
const peer = new Peer({
    config: {
        'iceServers': [
            { url: 'stun:stun.l.google.com:19302' },
            { url: 'stun:stun1.l.google.com:19302' },
            { url: 'stun:stun2.l.google.com:19302' },
            { url: 'stun:stun3.l.google.com:19302' },
            { url: 'stun:stun4.l.google.com:19302' }
        ]
    }
});
let activeConn = null;

const statusEl = document.getElementById('status-text');
const chatBox = document.getElementById('chat-box');
const myIdDisplay = document.getElementById('my-id');

// 1. Setup Identity
peer.on('open', (id) => {
    myIdDisplay.innerText = id;
});

// 2. Incoming Connections
peer.on('connection', (conn) => {
    setupConnection(conn);
});

// 3. Connect Function
function connectToFriend() {
    const targetId = document.getElementById('receiver-id').value;
    if (!targetId) return;
    const conn = peer.connect(targetId);
    setupConnection(conn);
}

function setupConnection(conn) {
    activeConn = conn;
    conn.on('open', () => {
        statusEl.innerText = "Status: Connected to Peer";
        statusEl.style.color = "#4ade80";
        appendMsg("System", "Secure link established.");
    });
    conn.on('data', handleData);
}

function handleData(data) {
    if (data.file) {
        const blob = new Blob([data.file], { type: data.filetype });
        const url = URL.createObjectURL(blob);
        appendMsg("Peer", `Sent a file: <a href="${url}" download="${data.filename}" style="color:cyan">Download ${data.filename}</a>`);
    } else {
        appendMsg("Peer", data);
    }
}

function sendChat() {
    const input = document.getElementById('msg-input');
    if (activeConn && input.value) {
        activeConn.send(input.value);
        appendMsg("You", input.value);
        input.value = "";
    }
}

function sendFile() {
    const file = document.getElementById('file-input').files[0];
    if (activeConn && file) {
        activeConn.send({ file: file, filename: file.name, filetype: file.type });
        appendMsg("You", `Shared file: ${file.name}`);
    }
}

function appendMsg(sender, text) {
    const div = document.createElement('div');
    div.className = `message ${sender.toLowerCase() === 'you' ? 'you' : 'peer'}`;
    div.innerHTML = `<strong>${sender}:</strong> ${text}`;
    chatBox.appendChild(div);
    chatBox.scrollTop = chatBox.scrollHeight;
}

// Copy to Clipboard feature
document.getElementById('copy-btn').onclick = () => {
    navigator.clipboard.writeText(myIdDisplay.innerText);
    alert("Passkey copied!");
};
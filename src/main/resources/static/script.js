
let stompClient = null;

function connect() {
    const username = document.getElementById("username").value.trim();

    if (!username) {
        alert("Please enter your username!");
        return;
    }

    stompClient = new StompJs.Client({
      brokerURL: `${window.location.protocol === "https:" ? "wss:" : "ws:"}

        onConnect: function () {
            document.getElementById("connectionStatus").innerText = "Connected";
            document.getElementById("connectionStatus").style.background = "#16a34a";

            document.getElementById("connectBtn").disabled = true;
            document.getElementById("username").disabled = true;
            document.getElementById("messageInput").disabled = false;
            document.getElementById("sendBtn").disabled = false;

            // Subscribe to the general chat room
            stompClient.subscribe("/topic/general", function (response) {
                const message = JSON.parse(response.body);
                displayMessage(message);
            });

            // Load previous messages from PostgreSQL
            loadMessages();
        },

        onStompError: function (frame) {
            console.error("STOMP error:", frame);
            alert("WebSocket error: " + (frame.headers.message || "Unknown error"));
        },

        onWebSocketError: function (error) {
            console.error("WebSocket error:", error);
            alert("Unable to connect to the chat server.");
        }
    });

    stompClient.activate();
}


function sendMessage() {
    const content = document.getElementById("messageInput").value.trim();
    const username = document.getElementById("username").value.trim();

    if (!content) {
        return;
    }

    const message = {
        sender: username,
        content: content,
        roomId: "general",
        timestamp: new Date().toISOString()
    };

    stompClient.publish({
        destination: "/app/chat.sendMessage",
        body: JSON.stringify(message)
    });

    document.getElementById("messageInput").value = "";
}


function displayMessage(message) {
    const messagesDiv = document.getElementById("messages");

    const welcome = messagesDiv.querySelector(".welcome");
    if (welcome) {
        welcome.remove();
    }

    const messageElement = document.createElement("div");
    messageElement.className = "message";

    const sender = document.createElement("strong");
    sender.textContent = message.sender || "Unknown";

    const content = document.createElement("span");
    content.textContent = message.content || "";

    const time = document.createElement("small");
    time.textContent = message.timestamp
        ? new Date(message.timestamp).toLocaleTimeString()
        : "";

    messageElement.appendChild(sender);
    messageElement.appendChild(content);
    messageElement.appendChild(time);

    messagesDiv.appendChild(messageElement);
    messagesDiv.scrollTop = messagesDiv.scrollHeight;
}


function loadMessages() {
    fetch("/api/messages/room/general")
        .then(response => {
            if (!response.ok) {
                throw new Error("Could not load messages");
            }
            return response.json();
        })
        .then(messages => {
            messages.forEach(message => displayMessage(message));
        })
        .catch(error => {
            console.error("Message history error:", error);
        });
}


// Send message when Enter key is pressed
document.getElementById("messageInput").addEventListener("keydown", function (event) {
    if (event.key === "Enter") {
        sendMessage();
    }
});

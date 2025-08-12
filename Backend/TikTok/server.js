const dgram = require("dgram");
const { WebcastPushConnection } = require("tiktok-live-connector");

const socket = dgram.createSocket("udp4");
const MINECRAFT_SERVER_IP = "127.0.0.1";
const MINECRAFT_SERVER_PORT = 25565;

let isLive = false;

socket.on("error", (err) => {
    console.error("❌ UDP Socket Error:", err);
});

const tiktokLiveConnection = new WebcastPushConnection("your_tiktok_nickname", {
    //sessionId: "", [optional]
    processInitialData: false,
    enableExtendedGiftInfo: true,
    enableWebsocketUpgrade: true,
    requestPollingIntervalMs: 2000
});

tiktokLiveConnection.connect().catch(err => {
    if (err.message.includes("LIVE has ended")) {
        console.log("🛑 Live stream has ended.");
    }
    else if (err.message.includes("Cannot read properties of undefined (reading 'display_id')")) {
        console.log("🚀 Connected to live. [The username did not display due to missing sessionId]");
    }
    else {
        console.error("❌ Connection failed:", err);
    }
});

tiktokLiveConnection.on('connected', (state) => {
    isLive = true;
    let username = state.roomInfo.owner.display_id;

    console.log("🚀 Connected to " + username + "'s live");
});

let retryCount = 0;
const maxRetries = 3;

tiktokLiveConnection.on('disconnected', () => {
    console.error("⚠️  Disconnected from TikTok Live.");

    if (!isLive) {
        console.log("🚫 Stream has ended. No re-connections.");
        return;
    }

    if (retryCount < maxRetries) {
        retryCount++;
        console.log(`🔄 Attempting to reconnect... (${retryCount}/${maxRetries})`);

        setTimeout(() => {
            tiktokLiveConnection.connect()
                .then(() => {
                    console.log("✅ Reconnected successfully!");
                    retryCount = 0;
                })
                .catch(err => {
                    console.error("❌ Reconnection failed:", err);
                    if (retryCount >= maxRetries) {
                        console.error("🚫 Max reconnection attempts reached.");
                    }
                });
        }, 5000);
    } else {
        console.error("🚫 Max reconnection attempts reached.");
    }
});

tiktokLiveConnection.on('streamEnd', () => {
    const currentTime = new Date().toLocaleString();
    console.log(`🛑 Live stream has ended at ${currentTime}`);
    isLive = false;
});

function sendToMinecraft(data) {
    const message = JSON.stringify(data);
    socket.send(message, MINECRAFT_SERVER_PORT, MINECRAFT_SERVER_IP, (err) => {
        if (err) {
            console.error("⚠️ Failed to send data to Minecraft:", err);
        } else {
            console.log("✅ Sent to Minecraft:", message);
        }
    });
}

tiktokLiveConnection.on('chat', (data) => {
    sendToMinecraft({
        type: "chat",
        username: data.nickname,
        message: data.comment
    });
});


tiktokLiveConnection.on('gift', (data) => {
    if (data.giftType !== 1 || data.repeatEnd) {
        sendToMinecraft({
            type: "gift",
            username: data.nickname,
            gift: data.giftName,
            count: data.repeatCount,
            coins: data.diamondCount * data.repeatCount
        });
    }
});

tiktokLiveConnection.on('follow', (data) => {
    sendToMinecraft({
        type: "follow",
        username: data.nickname
    });
});

tiktokLiveConnection.on('share', (data) => {
    sendToMinecraft({
        type: "share",
        username: data.nickname 
    });
});

let initialLikes = null;
let nextMilestone = null;

tiktokLiveConnection.on('like', (data) => {
    if (!data || typeof data.totalLikeCount !== 'number') return;

    if (initialLikes === null) {
        initialLikes = data.totalLikeCount;
        nextMilestone = Math.ceil(initialLikes / 250) * 250;
        return;
    }

    sendToMinecraft({
        type: "like",
        username: data.nickname
    });

    while (data.totalLikeCount >= nextMilestone) {
        sendToMinecraft({
            type: "like_milestone",
            likes: nextMilestone
        });
        nextMilestone += 250;
    }
});
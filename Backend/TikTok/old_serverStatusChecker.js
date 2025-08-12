const axios = require("axios");

class ServerStatusChecker {
    static async isServerOnline(url) {
        try {
            const response = await axios.get(`${url}/status`, { timeout: 5000 });
            return response.status === 200 && response.data.status === "online";
        } catch (error) {
            console.error("❌ Server check failed:", error.message);
            return false;
        }
    }
}

module.exports = ServerStatusChecker;
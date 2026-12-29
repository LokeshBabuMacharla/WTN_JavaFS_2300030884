/**
 * RoutePulse Frontend <-> Spring Boot API Gateway Adapter
 * Flip USE_LIVE_BACKEND to true once Eureka (8761) + API Gateway (8090) are running.
 */
window.ROUTEPULSE_CONFIG = {
  USE_LIVE_BACKEND: false,
  API_GATEWAY_URL: "http://localhost:8090",
  ENDPOINTS: {
    register: "/api/auth/register",
    login: "/api/auth/login",
    buses: "/api/buses",
    search: "/api/routes/search",
    book: "/api/bookings",
    cancel: "/api/bookings/{pnr}/cancel",
    history: "/api/bookings/user/{userId}",
    pay: "/api/payments/process",
    notifications: "/api/notifications"
  }
};

window.RoutePulseAPI = {
  token: localStorage.getItem("rp_jwt_token") || null,

  url(path) {
    return window.ROUTEPULSE_CONFIG.API_GATEWAY_URL.replace(/\/$/, "") + path;
  },

  headers() {
    const h = { "Content-Type": "application/json" };
    if (this.token) h["Authorization"] = "Bearer " + this.token;
    return h;
  },

  async request(path, options = {}) {
    if (!window.ROUTEPULSE_CONFIG.USE_LIVE_BACKEND) {
      return { live: false, skipped: true };
    }
    const res = await fetch(this.url(path), {
      ...options,
      headers: { ...this.headers(), ...(options.headers || {}) }
    });
    const data = await res.json().catch(() => ({}));
    if (!res.ok) throw new Error(data.message || data.error || "API error " + res.status);
    return { live: true, data };
  },

  register(payload) {
    return this.request(window.ROUTEPULSE_CONFIG.ENDPOINTS.register, {
      method: "POST", body: JSON.stringify(payload)
    });
  },

  async login(payload) {
    const out = await this.request(window.ROUTEPULSE_CONFIG.ENDPOINTS.login, {
      method: "POST", body: JSON.stringify(payload)
    });
    if (out.live && out.data && out.data.token) {
      this.token = out.data.token;
      localStorage.setItem("rp_jwt_token", this.token);
    }
    return out;
  },

  searchRoutes(from, to, date) {
    const q = new URLSearchParams({ from, to, date: date || "" }).toString();
    return this.request(window.ROUTEPULSE_CONFIG.ENDPOINTS.search + "?" + q);
  },

  createBooking(payload) {
    return this.request(window.ROUTEPULSE_CONFIG.ENDPOINTS.book, {
      method: "POST", body: JSON.stringify(payload)
    });
  },

  processPayment(payload) {
    return this.request(window.ROUTEPULSE_CONFIG.ENDPOINTS.pay, {
      method: "POST", body: JSON.stringify(payload)
    });
  },

  cancelBooking(pnr) {
    const p = window.ROUTEPULSE_CONFIG.ENDPOINTS.cancel.replace("{pnr}", encodeURIComponent(pnr));
    return this.request(p, { method: "POST" });
  },

  getHistory(userId) {
    const p = window.ROUTEPULSE_CONFIG.ENDPOINTS.history.replace("{userId}", encodeURIComponent(userId));
    return this.request(p);
  }
};

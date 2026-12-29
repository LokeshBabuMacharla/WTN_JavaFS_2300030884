// LIVE SPRING BOOT API GATEWAY CONFIGURATION
export const API_BASE_URL = "http://localhost:8090";
export const USE_LIVE_BACKEND = true;

function getToken() {
  return localStorage.getItem("rp_token") || "";
}

async function request(path, options = {}) {
  const token = getToken();
  const headers = {
    "Content-Type": "application/json",
    ...(token ? { Authorization: `Bearer ${token}` } : {}),
    ...(options.headers || {}),
  };

  const res = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers,
  });

  if (res.status === 204) return null;
  const text = await res.text();
  const data = text ? JSON.parse(text) : null;

  if (!res.ok) {
    throw new Error(data?.message || data?.error || `Request failed (${res.status})`);
  }
  return data;
}

export const api = {
  // Health Check
  checkGatewayHealth: () => fetch(`${API_BASE_URL}/api/routes/health`).then((r) => r.ok).catch(() => false),

  // Auth Service (8081)
  login: (payload) => request("/api/auth/login", { method: "POST", body: JSON.stringify(payload) }),
  register: (payload) => request("/api/auth/register", { method: "POST", body: JSON.stringify(payload) }),
  me: () => request("/api/auth/me"),

  // Passenger Service (8082)
  getPassengers: () => request("/api/passengers"),
  savePassenger: (payload) => request("/api/passengers", { method: "POST", body: JSON.stringify(payload) }),

  // Bus & Operator Service (8083)
  getOperators: () => request("/api/operators"),
  createOperator: (payload) => request("/api/operators", { method: "POST", body: JSON.stringify(payload) }),
  updateOperator: (id, payload) => request(`/api/operators/${id}`, { method: "PUT", body: JSON.stringify(payload) }),
  deleteOperator: (id) => request(`/api/operators/${id}`, { method: "DELETE" }),

  getBuses: () => request("/api/buses"),
  createBus: (payload) => request("/api/buses", { method: "POST", body: JSON.stringify(payload) }),
  updateBus: (id, payload) => request(`/api/buses/${id}`, { method: "PUT", body: JSON.stringify(payload) }),
  deleteBus: (id) => request(`/api/buses/${id}`, { method: "DELETE" }),

  // Route & Schedule Service (8084)
  getRoutes: () => request("/api/routes"),
  createRoute: (payload) => request("/api/routes", { method: "POST", body: JSON.stringify(payload) }),
  deleteRoute: (id) => request(`/api/routes/${id}`, { method: "DELETE" }),

  getSchedules: () => request("/api/schedules"),
  searchSchedules: (source, destination) =>
    request(`/api/schedules/search?source=${encodeURIComponent(source)}&destination=${encodeURIComponent(destination)}`),
  createSchedule: (payload) => request("/api/schedules", { method: "POST", body: JSON.stringify(payload) }),
  updateSchedule: (id, payload) => request(`/api/schedules/${id}`, { method: "PUT", body: JSON.stringify(payload) }),
  deleteSchedule: (id) => request(`/api/schedules/${id}`, { method: "DELETE" }),

  // Booking Service (8085)
  getBookings: () => request("/api/bookings"),
  getBookingsByEmail: (email) => request(`/api/bookings/by-email/${encodeURIComponent(email)}`),
  getBookedSeats: (scheduleId, date) =>
    request(`/api/bookings/schedules/${scheduleId}/booked-seats?date=${encodeURIComponent(date)}`),
  createBooking: (payload) => request("/api/bookings", { method: "POST", body: JSON.stringify(payload) }),
  cancelBooking: (pnr) => request(`/api/bookings/${encodeURIComponent(pnr)}/cancel`, { method: "PUT" }),

  // Payment Service (8086)
  processPayment: (payload) => request("/api/payments", { method: "POST", body: JSON.stringify(payload) }),
  refundPayment: (pnr) => request(`/api/payments/${encodeURIComponent(pnr)}/refund`, { method: "POST" }),

  // Notification Service (8087)
  getNotifications: () => request("/api/notifications"),
};

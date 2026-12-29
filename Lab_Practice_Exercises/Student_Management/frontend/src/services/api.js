export const API_BASE = "http://localhost:8095";

async function req(path, opts = {}) {
  const res = await fetch(`${API_BASE}${path}`, {
    headers: { "Content-Type": "application/json", ...(opts.headers || {}) },
    ...opts,
  });
  if (res.status === 204) return null;
  const data = await res.json().catch(() => null);
  if (!res.ok) throw new Error(data?.message || `Error ${res.status}`);
  return data;
}

export const smsApi = {
  checkHealth: () => fetch(`${API_BASE}/api/students/health`).then((r) => r.ok).catch(() => false),
  getStudents: () => req("/api/students"),
  searchStudents: (q) => req(`/api/students/search?q=${encodeURIComponent(q)}`),
  createStudent: (p) => req("/api/students", { method: "POST", body: JSON.stringify(p) }),
  updateStudent: (id, p) => req(`/api/students/${id}`, { method: "PUT", body: JSON.stringify(p) }),
  deleteStudent: (id) => req(`/api/students/${id}`, { method: "DELETE" }),

  getCourses: () => req("/api/courses"),
  createCourse: (p) => req("/api/courses", { method: "POST", body: JSON.stringify(p) }),
  deleteCourse: (id) => req(`/api/courses/${id}`, { method: "DELETE" }),

  getMarks: () => req("/api/marks"),
  createMarks: (p) => req("/api/marks", { method: "POST", body: JSON.stringify(p) }),
  deleteMarks: (id) => req(`/api/marks/${id}`, { method: "DELETE" }),
  checkResilience: () => req("/api/marks/resilience-check"),
};

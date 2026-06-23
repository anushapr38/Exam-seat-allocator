const API_BASE_URL = "http://localhost:8080/api";

async function request(path, options = {}) {
  const response = await fetch(`${API_BASE_URL}${path}`, {
    headers: {
      "Content-Type": "application/json",
      ...(options.headers || {})
    },
    ...options
  });

  if (!response.ok) {
    throw new Error(await response.text());
  }

  const contentType = response.headers.get("content-type") || "";
  return contentType.includes("application/json") ? response.json() : response.text();
}

export const api = {
  login: (payload) => request("/auth/login", { method: "POST", body: JSON.stringify(payload) }),
  getDashboard: () => request("/dashboard"),
  getStudents: () => request("/students"),
  createStudent: (payload) => request("/students", { method: "POST", body: JSON.stringify(payload) }),
  uploadStudents: (file) => {
    const formData = new FormData();
    formData.append("file", file);
    return fetch(`${API_BASE_URL}/students/upload`, { method: "POST", body: formData }).then(async (response) => {
      if (!response.ok) throw new Error(await response.text());
      return response.json();
    });
  },
  getRooms: () => request("/rooms"),
  createRoom: (payload) => request("/rooms", { method: "POST", body: JSON.stringify(payload) }),
  deleteRoom: (id) => request(`/rooms/${id}`, { method: "DELETE" }),
  generateAllocation: () => request("/allocations/generate", { method: "POST" }),
  getAllocation: () => request("/allocations"),
  clearAllocation: () => request("/allocations", { method: "DELETE" }),
  searchStudent: (usn) => request(`/allocations/search/${encodeURIComponent(usn)}`),
  exportSeating: () => request("/allocations/export/seating"),
  exportAttendance: () => request("/allocations/export/attendance"),
  getInvigilators: () => request("/invigilators"),
  createInvigilator: (payload) => request("/invigilators", { method: "POST", body: JSON.stringify(payload) })
};

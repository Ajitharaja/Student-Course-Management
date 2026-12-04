const rawApi = import.meta.env.VITE_API_URL || "http://localhost:8080";

export const API_ORIGIN = rawApi.replace(/\/+$/, "");
export const API_BASE = `${API_ORIGIN}/api`;
export const WS_URL = API_ORIGIN.replace(/^http/, "ws") + "/ws";
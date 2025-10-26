import axios from "axios";

const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL || "http://localhost:8080";

const client = axios.create({
  baseURL: `${API_BASE_URL}/api`,
  headers: {
    "Content-Type": "application/json"
  }
});

client.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response) {
      throw error.response.data ?? error.response;
    }
    throw error;
  }
);

export interface LoginResponse {
  token: string;
  user: any;
}

export const loginRequest = async (email: string, password: string): Promise<LoginResponse> => {
  const { data } = await client.post<LoginResponse>("/auth/login", { email, password });
  return data;
};

export const registerRequest = async (payload: { email: string; password: string; firstName: string; lastName: string; phone?: string }) => {
  const { data } = await client.post<LoginResponse>("/auth/register", payload);
  return data;
};

export const getProfile = async (token: string) => {
  const { data } = await client.get("/users/me", {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });
  return data;
};

export const fetchMenu = async () => {
  const { data } = await client.get("/public/menu/items");
  return data;
};

export const fetchCategories = async () => {
  const { data } = await client.get("/public/menu/categories");
  return data;
};

export const fetchOrders = async (token: string) => {
  const { data } = await client.get("/orders/me", {
    headers: { Authorization: `Bearer ${token}` }
  });
  return data;
};

export const createOrder = async (
  token: string,
  payload: { items: { menuItemId: number; quantity: number }[]; specialInstructions?: string }
) => {
  const { data } = await client.post("/orders", payload, {
    headers: { Authorization: `Bearer ${token}` }
  });
  return data;
};

export const fetchAnalytics = async (token: string, start: string, end: string) => {
  const { data } = await client.get("/admin/analytics/summary", {
    params: { start, end },
    headers: { Authorization: `Bearer ${token}` }
  });
  return data;
};

export const fetchAdminOrders = async (token: string) => {
  const { data } = await client.get("/orders", {
    headers: { Authorization: `Bearer ${token}` }
  });
  return data;
};

export const updateOrderStatus = async (token: string, orderId: number, status: string) => {
  const { data } = await client.patch(
    `/admin/orders/${orderId}/status`,
    { status },
    {
      headers: { Authorization: `Bearer ${token}` }
    }
  );
  return data;
};

export const updateProfile = async (
  token: string,
  payload: { firstName: string; lastName: string; phone?: string; avatarUrl?: string; dietaryPreferences?: string[] }
) => {
  const { data } = await client.put("/users/me", payload, {
    headers: { Authorization: `Bearer ${token}` }
  });
  return data;
};

export const checkoutOrder = async (token: string, orderId: number) => {
  const { data } = await client.post(
    "/payments",
    { orderId, paymentMethodId: "default", provider: "stripe" },
    {
      headers: { Authorization: `Bearer ${token}` }
    }
  );
  return data;
};

export default client;

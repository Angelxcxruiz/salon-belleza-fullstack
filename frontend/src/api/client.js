import axios from 'axios';

const authBase = import.meta.env.VITE_API_BASE_AUTH || 'http://localhost:8081/api';
const appointmentsBase = import.meta.env.VITE_API_BASE_APPOINTMENTS || 'http://localhost:8082/api';
const productsBase = import.meta.env.VITE_API_BASE_PRODUCTS || 'http://localhost:8083/api';

function createClient(baseURL) {
  const client = axios.create({ baseURL });
  client.interceptors.request.use((config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  });
  return client;
}

export const authApi = createClient(authBase);
export const appointmentsApi = createClient(appointmentsBase);
export const productsApi = createClient(productsBase);

import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Add token to requests
api.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

// Handle response errors
api.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      window.location.href = '/login';
    }
    return Promise.reject(error);
  }
);

// Auth APIs
export const authAPI = {
  login: (credentials) => api.post('/auth/login', credentials),
  signup: (userData) => api.post('/auth/signup', userData),
};

// Transaction APIs
export const transactionAPI = {
  getAll: () => api.get('/transactions'),
  getById: (id) => api.get(`/transactions/${id}`),
  getByType: (type) => api.get(`/transactions/type/${type}`),
  getByDateRange: (startDate, endDate) => api.get(`/transactions/date-range?startDate=${startDate}&endDate=${endDate}`),
  create: (data) => api.post('/transactions', data),
  update: (id, data) => api.put(`/transactions/${id}`, data),
  delete: (id) => api.delete(`/transactions/${id}`),
};

// Budget APIs
export const budgetAPI = {
  getAll: () => api.get('/budgets'),
  getActive: () => api.get('/budgets/active'),
  getById: (id) => api.get(`/budgets/${id}`),
  create: (data) => api.post('/budgets', data),
  update: (id, data) => api.put(`/budgets/${id}`, data),
  delete: (id) => api.delete(`/budgets/${id}`),
};

// Goal APIs
export const goalAPI = {
  getAll: () => api.get('/goals'),
  getByStatus: (status) => api.get(`/goals/status/${status}`),
  getById: (id) => api.get(`/goals/${id}`),
  create: (data) => api.post('/goals', data),
  update: (id, data) => api.put(`/goals/${id}`, data),
  contribute: (id, amount) => api.post(`/goals/${id}/contribute`, { amount }),
  delete: (id) => api.delete(`/goals/${id}`),
};

// Dashboard APIs
export const dashboardAPI = {
  getData: () => api.get('/dashboard'),
};

// Report APIs
export const reportAPI = {
  exportCSV: (startDate, endDate) => 
    api.get(`/reports/export/csv?startDate=${startDate}&endDate=${endDate}`, { responseType: 'blob' }),
  exportPDF: (startDate, endDate) => 
    api.get(`/reports/export/pdf?startDate=${startDate}&endDate=${endDate}`, { responseType: 'blob' }),
};

export default api;

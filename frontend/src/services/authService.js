import apiClient from './apiClient';

export const login = async (credentials) => {
  const response = await apiClient.post('/auth/login', credentials);
  return response.data;
};

export const register = async (userData) => {
  const response = await apiClient.post('/auth/register', userData);
  return response.data;
};

export const getCurrentUser = async () => {
  const response = await apiClient.get('/auth/me');
  return response.data;
};

export const logout = async () => {
  // No backend logout endpoint needed as we're using JWT stateless auth
  // Just clear the token from localStorage
  localStorage.removeItem('token');
};

export default {
  login,
  register,
  getCurrentUser,
  logout,
};


import apiClient from './apiClient';

export const getTasks = async () => {
  const response = await apiClient.get('/tasks');
  return response.data;
};

export const getTaskById = async (id) => {
  const response = await apiClient.get(`/tasks/${id}`);
  return response.data;
};

export const createTask = async (taskData) => {
  const response = await apiClient.post('/tasks', taskData);
  return response.data;
};

export const updateTask = async (id, taskData) => {
  const response = await apiClient.put(`/tasks/${id}`, taskData);
  return response.data;
};

export const updateTaskStatus = async (id, status) => {
  const response = await apiClient.put(`/tasks/${id}/status`, { status });
  return response.data;
};

export const assignTask = async (id, userId) => {
  const response = await apiClient.put(`/tasks/${id}/assign`, { userId });
  return response.data;
};

export const deleteTask = async (id) => {
  const response = await apiClient.delete(`/tasks/${id}`);
  return response.data;
};

export const getTasksByUser = async (userId) => {
  const response = await apiClient.get(`/tasks/user/${userId}`);
  return response.data;
};

export const getTasksByWorkflow = async (workflowId) => {
  const response = await apiClient.get(`/tasks/workflow/${workflowId}`);
  return response.data;
};

export default {
  getTasks,
  getTaskById,
  createTask,
  updateTask,
  updateTaskStatus,
  assignTask,
  deleteTask,
  getTasksByUser,
  getTasksByWorkflow,
};


import apiClient from './apiClient';

export const getWorkflows = async () => {
  const response = await apiClient.get('/workflows');
  return response.data;
};

export const getWorkflowById = async (id) => {
  const response = await apiClient.get(`/workflows/${id}`);
  return response.data;
};

export const createWorkflow = async (workflowData) => {
  const response = await apiClient.post('/workflows', workflowData);
  return response.data;
};

export const updateWorkflow = async (id, workflowData) => {
  const response = await apiClient.put(`/workflows/${id}`, workflowData);
  return response.data;
};

export const deleteWorkflow = async (id) => {
  const response = await apiClient.delete(`/workflows/${id}`);
  return response.data;
};

export const getWorkflowsByUser = async (userId) => {
  const response = await apiClient.get(`/workflows/user/${userId}`);
  return response.data;
};

export default {
  getWorkflows,
  getWorkflowById,
  createWorkflow,
  updateWorkflow,
  deleteWorkflow,
  getWorkflowsByUser,
};


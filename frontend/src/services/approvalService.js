import apiClient from './apiClient';

export const getApprovals = async () => {
  const response = await apiClient.get('/approvals');
  return response.data;
};

export const getApprovalById = async (id) => {
  const response = await apiClient.get(`/approvals/${id}`);
  return response.data;
};

export const createApproval = async (approvalData) => {
  const response = await apiClient.post('/approvals', approvalData);
  return response.data;
};

export const approveTask = async (taskId, comments = '') => {
  const response = await apiClient.post('/approvals/approve', {
    taskId,
    comments,
  });
  return response.data;
};

export const rejectTask = async (taskId, comments) => {
  const response = await apiClient.post('/approvals/reject', {
    taskId,
    comments,
  });
  return response.data;
};

export const getApprovalsByTask = async (taskId) => {
  const response = await apiClient.get(`/approvals/task/${taskId}`);
  return response.data;
};

export const getApprovalsByUser = async (userId) => {
  const response = await apiClient.get(`/approvals/user/${userId}`);
  return response.data;
};

export const deleteApproval = async (id) => {
  const response = await apiClient.delete(`/approvals/${id}`);
  return response.data;
};

export default {
  getApprovals,
  getApprovalById,
  createApproval,
  approveTask,
  rejectTask,
  getApprovalsByTask,
  getApprovalsByUser,
  deleteApproval,
};


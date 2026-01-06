import React, { useState, useEffect } from 'react';
import {
  Box,
  Button,
  Card,
  CardContent,
  Typography,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Paper,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Chip,
  CircularProgress,
  Alert,
  IconButton,
} from '@mui/material';
import {
  CheckCircle as ApproveIcon,
  Cancel as RejectIcon,
  Visibility as ViewIcon,
} from '@mui/icons-material';
import { useForm } from 'react-hook-form';
import { useAuth } from '../context/AuthContext';
import * as approvalService from '../services/approvalService';
import * as taskService from '../services/taskService';

function Approvals() {
  const { user } = useAuth();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [approvals, setApprovals] = useState([]);
  const [dialogOpen, setDialogOpen] = useState(false);
  const [approvalAction, setApprovalAction] = useState(null);
  const [selectedTask, setSelectedTask] = useState(null);

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm();

  useEffect(() => {
    loadApprovals();
  }, []);

  const loadApprovals = async () => {
    try {
      setLoading(true);
      const data = await approvalService.getApprovals();
      setApprovals(data);
    } catch (error) {
      console.error('Error loading approvals:', error);
      setError('Failed to load approvals');
    } finally {
      setLoading(false);
    }
  };

  const handleApproveTask = (task) => {
    setSelectedTask(task);
    setApprovalAction('approve');
    reset({ comments: '' });
    setDialogOpen(true);
  };

  const handleRejectTask = (task) => {
    setSelectedTask(task);
    setApprovalAction('reject');
    reset({ comments: '' });
    setDialogOpen(true);
  };

  const onSubmit = async (data) => {
    try {
      if (approvalAction === 'approve') {
        await approvalService.approveTask(selectedTask.taskId, data.comments);
      } else {
        await approvalService.rejectTask(selectedTask.taskId, data.comments);
      }
      
      setDialogOpen(false);
      await loadApprovals();
      
      // Update task status
      const newStatus = approvalAction === 'approve' ? 'Completed' : 'Rejected';
      await taskService.updateTaskStatus(selectedTask.taskId, newStatus);
      
    } catch (error) {
      console.error('Error processing approval:', error);
      setError('Failed to process approval');
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'Approved':
        return 'success';
      case 'Rejected':
        return 'error';
      default:
        return 'default';
    }
  };

  // Filter approvals based on user role and permissions
  const filteredApprovals = approvals.filter(approval => {
    // Admins can see all approvals
    if (user.role === 'Admin') return true;
    
    // Managers and Employees can see their own approvals or approvals for their tasks
    return approval.approvedBy === user.userId || approval.taskAssignedTo === user.userId;
  });

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <CircularProgress />
      </Box>
    );
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Approvals
      </Typography>
      <Typography variant="body1" color="textSecondary" sx={{ mb: 4 }}>
        Review and approve task submissions
      </Typography>

      {error && (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      )}

      <Card>
        <CardContent>
          <TableContainer>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>Task Name</TableCell>
                  <TableCell>Workflow</TableCell>
                  <TableCell>Assigned To</TableCell>
                  <TableCell>Approved By</TableCell>
                  <TableCell>Status</TableCell>
                  <TableCell>Comments</TableCell>
                  <TableCell>Date</TableCell>
                  <TableCell>Actions</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {filteredApprovals.map((approval) => (
                  <TableRow key={approval.approvalId}>
                    <TableCell>
                      <Typography variant="subtitle2">
                        {approval.taskName || 'N/A'}
                      </Typography>
                    </TableCell>
                    <TableCell>{approval.workflowName || 'N/A'}</TableCell>
                    <TableCell>{approval.assignedToUsername || 'Unassigned'}</TableCell>
                    <TableCell>{approval.approvedByUsername || 'N/A'}</TableCell>
                    <TableCell>
                      <Chip
                        label={approval.approvalStatus}
                        color={getStatusColor(approval.approvalStatus)}
                        size="small"
                      />
                    </TableCell>
                    <TableCell>
                      {approval.comments ? 
                        (approval.comments.length > 30 ? 
                          approval.comments.substring(0, 30) + '...' : 
                          approval.comments
                        ) : 
                        'No comments'
                      }
                    </TableCell>
                    <TableCell>
                      {approval.approvedAt ? new Date(approval.approvedAt).toLocaleDateString() : 'N/A'}
                    </TableCell>
                    <TableCell>
                      <IconButton
                        size="small"
                        title="View Details"
                      >
                        <ViewIcon />
                      </IconButton>
                      {/* Show approve/reject buttons for pending items or if user has permission */}
                      {(!approval.approvalStatus || approval.approvalStatus === 'Pending') && 
                       (user.role === 'Admin' || user.role === 'Manager') && (
                        <>
                          <IconButton
                            size="small"
                            onClick={() => handleApproveTask(approval)}
                            title="Approve"
                            color="success"
                          >
                            <ApproveIcon />
                          </IconButton>
                          <IconButton
                            size="small"
                            onClick={() => handleRejectTask(approval)}
                            title="Reject"
                            color="error"
                          >
                            <RejectIcon />
                          </IconButton>
                        </>
                      )}
                    </TableCell>
                  </TableRow>
                ))}
                {filteredApprovals.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={8} align="center">
                      No approvals found
                    </TableCell>
                  </TableRow>
                )}
              </TableBody>
            </Table>
          </TableContainer>
        </CardContent>
      </Card>

      {/* Approval Action Dialog */}
      <Dialog open={dialogOpen} onClose={() => setDialogOpen(false)} maxWidth="sm" fullWidth>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogTitle>
            {approvalAction === 'approve' ? 'Approve Task' : 'Reject Task'}
          </DialogTitle>
          <DialogContent>
            <Typography variant="body2" color="textSecondary" sx={{ mb: 2 }}>
              Task: {selectedTask?.taskName}
            </Typography>
            <TextField
              margin="normal"
              fullWidth
              label="Comments"
              multiline
              rows={4}
              placeholder={`Add your comments for ${approvalAction}...`}
              {...register('comments', { 
                required: approvalAction === 'reject' ? 'Comments are required for rejection' : false 
              })}
              error={!!errors.comments}
              helperText={errors.comments?.message || (approvalAction === 'reject' ? 'Comments are required when rejecting a task' : 'Optional')}
            />
          </DialogContent>
          <DialogActions>
            <Button onClick={() => setDialogOpen(false)}>Cancel</Button>
            <Button 
              type="submit" 
              variant="contained" 
              color={approvalAction === 'approve' ? 'success' : 'error'}
            >
              {approvalAction === 'approve' ? 'Approve' : 'Reject'}
            </Button>
          </DialogActions>
        </form>
      </Dialog>
    </Box>
  );
}

export default Approvals;


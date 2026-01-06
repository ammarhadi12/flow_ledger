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
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  Chip,
  CircularProgress,
  Alert,
  IconButton,
} from '@mui/material';
import {
  Add as AddIcon,
  Edit as EditIcon,
  Delete as DeleteIcon,
  Visibility as ViewIcon,
} from '@mui/icons-material';
import { useForm } from 'react-hook-form';
import { useAuth } from '../context/AuthContext';
import * as workflowService from '../services/workflowService';
import * as taskService from '../services/taskService';

function Workflows() {
  const { user } = useAuth();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [workflows, setWorkflows] = useState([]);
  const [tasks, setTasks] = useState([]);
  const [dialogOpen, setDialogOpen] = useState(false);
  const [editingWorkflow, setEditingWorkflow] = useState(null);
  const [viewTasksDialogOpen, setViewTasksDialogOpen] = useState(false);
  const [selectedWorkflowTasks, setSelectedWorkflowTasks] = useState([]);

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm();

  useEffect(() => {
    loadWorkflows();
    loadTasks();
  }, []);

  const loadWorkflows = async () => {
    try {
      setLoading(true);
      const data = await workflowService.getWorkflows();
      setWorkflows(data);
    } catch (error) {
      console.error('Error loading workflows:', error);
      setError('Failed to load workflows');
    } finally {
      setLoading(false);
    }
  };

  const loadTasks = async () => {
    try {
      const data = await taskService.getTasks();
      setTasks(data);
    } catch (error) {
      console.error('Error loading tasks:', error);
    }
  };

  const handleCreateWorkflow = () => {
    setEditingWorkflow(null);
    reset({
      workflowName: '',
      description: '',
    });
    setDialogOpen(true);
  };

  const handleEditWorkflow = (workflow) => {
    setEditingWorkflow(workflow);
    reset({
      workflowName: workflow.workflowName,
      description: workflow.description,
    });
    setDialogOpen(true);
  };

  const handleDeleteWorkflow = async (id) => {
    if (window.confirm('Are you sure you want to delete this workflow?')) {
      try {
        await workflowService.deleteWorkflow(id);
        await loadWorkflows();
      } catch (error) {
        console.error('Error deleting workflow:', error);
        setError('Failed to delete workflow');
      }
    }
  };

  const handleViewTasks = async (workflowId) => {
    try {
      const workflowTasks = tasks.filter(task => task.workflowId === workflowId);
      setSelectedWorkflowTasks(workflowTasks);
      setViewTasksDialogOpen(true);
    } catch (error) {
      console.error('Error loading workflow tasks:', error);
    }
  };

  const onSubmit = async (data) => {
    try {
      if (editingWorkflow) {
        await workflowService.updateWorkflow(editingWorkflow.workflowId, data);
      } else {
        await workflowService.createWorkflow({
          ...data,
          createdBy: user.userId,
        });
      }
      setDialogOpen(false);
      await loadWorkflows();
    } catch (error) {
      console.error('Error saving workflow:', error);
      setError('Failed to save workflow');
    }
  };

  const getTaskCount = (workflowId) => {
    return tasks.filter(task => task.workflowId === workflowId).length;
  };

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <CircularProgress />
      </Box>
    );
  }

  return (
    <Box>
      <Box display="flex" justifyContent="space-between" alignItems="center" mb={3}>
        <Typography variant="h4">Workflows</Typography>
        <Button
          variant="contained"
          startIcon={<AddIcon />}
          onClick={handleCreateWorkflow}
        >
          Create Workflow
        </Button>
      </Box>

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
                  <TableCell>Workflow Name</TableCell>
                  <TableCell>Description</TableCell>
                  <TableCell>Created By</TableCell>
                  <TableCell>Tasks</TableCell>
                  <TableCell>Created At</TableCell>
                  <TableCell>Actions</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {workflows.map((workflow) => (
                  <TableRow key={workflow.workflowId}>
                    <TableCell>
                      <Typography variant="subtitle2">
                        {workflow.workflowName}
                      </Typography>
                    </TableCell>
                    <TableCell>{workflow.description}</TableCell>
                    <TableCell>{workflow.createdByUsername || 'N/A'}</TableCell>
                    <TableCell>
                      <Chip
                        label={getTaskCount(workflow.workflowId)}
                        color="primary"
                        size="small"
                      />
                    </TableCell>
                    <TableCell>
                      {workflow.createdAt ? new Date(workflow.createdAt).toLocaleDateString() : 'N/A'}
                    </TableCell>
                    <TableCell>
                      <IconButton
                        size="small"
                        onClick={() => handleViewTasks(workflow.workflowId)}
                        title="View Tasks"
                      >
                        <ViewIcon />
                      </IconButton>
                      <IconButton
                        size="small"
                        onClick={() => handleEditWorkflow(workflow)}
                        title="Edit"
                      >
                        <EditIcon />
                      </IconButton>
                      <IconButton
                        size="small"
                        onClick={() => handleDeleteWorkflow(workflow.workflowId)}
                        title="Delete"
                      >
                        <DeleteIcon />
                      </IconButton>
                    </TableCell>
                  </TableRow>
                ))}
                {workflows.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={6} align="center">
                      No workflows found
                    </TableCell>
                  </TableRow>
                )}
              </TableBody>
            </Table>
          </TableContainer>
        </CardContent>
      </Card>

      {/* Create/Edit Workflow Dialog */}
      <Dialog open={dialogOpen} onClose={() => setDialogOpen(false)} maxWidth="sm" fullWidth>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogTitle>
            {editingWorkflow ? 'Edit Workflow' : 'Create New Workflow'}
          </DialogTitle>
          <DialogContent>
            <TextField
              margin="normal"
              required
              fullWidth
              label="Workflow Name"
              {...register('workflowName', { required: 'Workflow name is required' })}
              error={!!errors.workflowName}
              helperText={errors.workflowName?.message}
            />
            <TextField
              margin="normal"
              fullWidth
              label="Description"
              multiline
              rows={3}
              {...register('description')}
            />
          </DialogContent>
          <DialogActions>
            <Button onClick={() => setDialogOpen(false)}>Cancel</Button>
            <Button type="submit" variant="contained">
              {editingWorkflow ? 'Update' : 'Create'}
            </Button>
          </DialogActions>
        </form>
      </Dialog>

      {/* View Tasks Dialog */}
      <Dialog 
        open={viewTasksDialogOpen} 
        onClose={() => setViewTasksDialogOpen(false)} 
        maxWidth="md" 
        fullWidth
      >
        <DialogTitle>Workflow Tasks</DialogTitle>
        <DialogContent>
          {selectedWorkflowTasks.length > 0 ? (
            <TableContainer component={Paper} variant="outlined">
              <Table size="small">
                <TableHead>
                  <TableRow>
                    <TableCell>Task Name</TableCell>
                    <TableCell>Assigned To</TableCell>
                    <TableCell>Status</TableCell>
                    <TableCell>Step Order</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {selectedWorkflowTasks.map((task) => (
                    <TableRow key={task.taskId}>
                      <TableCell>{task.taskName}</TableCell>
                      <TableCell>{task.assignedToUsername || 'Unassigned'}</TableCell>
                      <TableCell>
                        <Chip
                          label={task.status}
                          color={
                            task.status === 'Completed' ? 'success' :
                            task.status === 'In Progress' ? 'warning' :
                            task.status === 'Rejected' ? 'error' : 'default'
                          }
                          size="small"
                        />
                      </TableCell>
                      <TableCell>{task.stepOrder}</TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </TableContainer>
          ) : (
            <Typography>No tasks found for this workflow</Typography>
          )}
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setViewTasksDialogOpen(false)}>Close</Button>
        </DialogActions>
      </Dialog>
    </Box>
  );
}

export default Workflows;


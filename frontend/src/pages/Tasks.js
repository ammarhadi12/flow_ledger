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
  Menu,
  MenuItem as MenuItemComponent,
} from '@mui/material';
import {
  Add as AddIcon,
  Edit as EditIcon,
  Delete as DeleteIcon,
  Assignment as TaskIcon,
  MoreVert as MoreVertIcon,
  PlayArrow as StartIcon,
  Check as CompleteIcon,
  Block as RejectIcon,
} from '@mui/icons-material';
import { useForm } from 'react-hook-form';
import { useAuth } from '../context/AuthContext';
import * as taskService from '../services/taskService';
import * as workflowService from '../services/workflowService';

function Tasks() {
  const { user } = useAuth();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [tasks, setTasks] = useState([]);
  const [workflows, setWorkflows] = useState([]);
  const [dialogOpen, setDialogOpen] = useState(false);
  const [editingTask, setEditingTask] = useState(null);
  const [actionMenuAnchor, setActionMenuAnchor] = useState(null);
  const [selectedTask, setSelectedTask] = useState(null);
  const [filterStatus, setFilterStatus] = useState('All');

  const {
    register,
    handleSubmit,
    reset,
    formState: { errors },
  } = useForm();

  useEffect(() => {
    loadTasks();
    loadWorkflows();
  }, []);

  const loadTasks = async () => {
    try {
      setLoading(true);
      const data = await taskService.getTasks();
      setTasks(data);
    } catch (error) {
      console.error('Error loading tasks:', error);
      setError('Failed to load tasks');
    } finally {
      setLoading(false);
    }
  };

  const loadWorkflows = async () => {
    try {
      const data = await workflowService.getWorkflows();
      setWorkflows(data);
    } catch (error) {
      console.error('Error loading workflows:', error);
    }
  };

  const handleCreateTask = () => {
    setEditingTask(null);
    reset({
      taskName: '',
      workflowId: '',
      assignedTo: '',
      stepOrder: 1,
    });
    setDialogOpen(true);
  };

  const handleEditTask = (task) => {
    setEditingTask(task);
    reset({
      taskName: task.taskName,
      workflowId: task.workflowId,
      assignedTo: task.assignedTo,
      stepOrder: task.stepOrder,
    });
    setDialogOpen(true);
  };

  const handleDeleteTask = async (id) => {
    if (window.confirm('Are you sure you want to delete this task?')) {
      try {
        await taskService.deleteTask(id);
        await loadTasks();
      } catch (error) {
        console.error('Error deleting task:', error);
        setError('Failed to delete task');
      }
    }
  };

  const handleTaskAction = async (action, taskId) => {
    try {
      switch (action) {
        case 'start':
          await taskService.updateTaskStatus(taskId, 'In Progress');
          break;
        case 'complete':
          await taskService.updateTaskStatus(taskId, 'Completed');
          break;
        case 'reject':
          await taskService.updateTaskStatus(taskId, 'Rejected');
          break;
      }
      await loadTasks();
      setActionMenuAnchor(null);
    } catch (error) {
      console.error('Error updating task status:', error);
      setError('Failed to update task status');
    }
  };

  const onSubmit = async (data) => {
    try {
      if (editingTask) {
        await taskService.updateTask(editingTask.taskId, data);
      } else {
        await taskService.createTask(data);
      }
      setDialogOpen(false);
      await loadTasks();
    } catch (error) {
      console.error('Error saving task:', error);
      setError('Failed to save task');
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'Completed':
        return 'success';
      case 'In Progress':
        return 'warning';
      case 'Rejected':
        return 'error';
      default:
        return 'default';
    }
  };

  const filteredTasks = tasks.filter(task => {
    if (filterStatus === 'All') return true;
    return task.status === filterStatus;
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
      <Box display="flex" justifyContent="space-between" alignItems="center" mb={3}>
        <Typography variant="h4">Tasks</Typography>
        <Box display="flex" gap={2}>
          <FormControl size="small" sx={{ minWidth: 120 }}>
            <InputLabel>Status Filter</InputLabel>
            <Select
              value={filterStatus}
              label="Status Filter"
              onChange={(e) => setFilterStatus(e.target.value)}
            >
              <MenuItem value="All">All</MenuItem>
              <MenuItem value="Pending">Pending</MenuItem>
              <MenuItem value="In Progress">In Progress</MenuItem>
              <MenuItem value="Completed">Completed</MenuItem>
              <MenuItem value="Rejected">Rejected</MenuItem>
            </Select>
          </FormControl>
          <Button
            variant="contained"
            startIcon={<AddIcon />}
            onClick={handleCreateTask}
          >
            Create Task
          </Button>
        </Box>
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
                  <TableCell>Task Name</TableCell>
                  <TableCell>Workflow</TableCell>
                  <TableCell>Assigned To</TableCell>
                  <TableCell>Status</TableCell>
                  <TableCell>Step Order</TableCell>
                  <TableCell>Created</TableCell>
                  <TableCell>Actions</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {filteredTasks.map((task) => (
                  <TableRow key={task.taskId}>
                    <TableCell>
                      <Typography variant="subtitle2">
                        {task.taskName}
                      </Typography>
                    </TableCell>
                    <TableCell>{task.workflowName || 'N/A'}</TableCell>
                    <TableCell>{task.assignedToUsername || 'Unassigned'}</TableCell>
                    <TableCell>
                      <Chip
                        label={task.status}
                        color={getStatusColor(task.status)}
                        size="small"
                      />
                    </TableCell>
                    <TableCell>{task.stepOrder}</TableCell>
                    <TableCell>
                      {task.createdAt ? new Date(task.createdAt).toLocaleDateString() : 'N/A'}
                    </TableCell>
                    <TableCell>
                      <IconButton
                        size="small"
                        onClick={(e) => {
                          setSelectedTask(task);
                          setActionMenuAnchor(e.currentTarget);
                        }}
                      >
                        <MoreVertIcon />
                      </IconButton>
                      <IconButton
                        size="small"
                        onClick={() => handleEditTask(task)}
                        title="Edit"
                      >
                        <EditIcon />
                      </IconButton>
                      <IconButton
                        size="small"
                        onClick={() => handleDeleteTask(task.taskId)}
                        title="Delete"
                      >
                        <DeleteIcon />
                      </IconButton>
                    </TableCell>
                  </TableRow>
                ))}
                {filteredTasks.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={7} align="center">
                      No tasks found
                    </TableCell>
                  </TableRow>
                )}
              </TableBody>
            </Table>
          </TableContainer>
        </CardContent>
      </Card>

      {/* Action Menu */}
      <Menu
        anchorEl={actionMenuAnchor}
        open={Boolean(actionMenuAnchor)}
        onClose={() => setActionMenuAnchor(null)}
      >
        <MenuItemComponent
          onClick={() => handleTaskAction('start', selectedTask?.taskId)}
          disabled={selectedTask?.status !== 'Pending'}
        >
          <StartIcon sx={{ mr: 1 }} />
          Start Task
        </MenuItemComponent>
        <MenuItemComponent
          onClick={() => handleTaskAction('complete', selectedTask?.taskId)}
          disabled={selectedTask?.status !== 'In Progress'}
        >
          <CompleteIcon sx={{ mr: 1 }} />
          Mark Complete
        </MenuItemComponent>
        <MenuItemComponent
          onClick={() => handleTaskAction('reject', selectedTask?.taskId)}
          disabled={selectedTask?.status === 'Completed' || selectedTask?.status === 'Rejected'}
        >
          <RejectIcon sx={{ mr: 1 }} />
          Reject Task
        </MenuItemComponent>
      </Menu>

      {/* Create/Edit Task Dialog */}
      <Dialog open={dialogOpen} onClose={() => setDialogOpen(false)} maxWidth="sm" fullWidth>
        <form onSubmit={handleSubmit(onSubmit)}>
          <DialogTitle>
            {editingTask ? 'Edit Task' : 'Create New Task'}
          </DialogTitle>
          <DialogContent>
            <TextField
              margin="normal"
              required
              fullWidth
              label="Task Name"
              {...register('taskName', { required: 'Task name is required' })}
              error={!!errors.taskName}
              helperText={errors.taskName?.message}
            />
            <FormControl fullWidth margin="normal">
              <InputLabel>Workflow</InputLabel>
              <Select
                {...register('workflowId', { required: 'Workflow is required' })}
                error={!!errors.workflowId}
              >
                {workflows.map((workflow) => (
                  <MenuItem key={workflow.workflowId} value={workflow.workflowId}>
                    {workflow.workflowName}
                  </MenuItem>
                ))}
              </Select>
            </FormControl>
            <TextField
              margin="normal"
              fullWidth
              label="Assigned To (User ID)"
              type="number"
              {...register('assignedTo')}
            />
            <TextField
              margin="normal"
              fullWidth
              label="Step Order"
              type="number"
              defaultValue={1}
              {...register('stepOrder', { 
                required: 'Step order is required',
                min: { value: 1, message: 'Step order must be at least 1' }
              })}
              error={!!errors.stepOrder}
              helperText={errors.stepOrder?.message}
            />
          </DialogContent>
          <DialogActions>
            <Button onClick={() => setDialogOpen(false)}>Cancel</Button>
            <Button type="submit" variant="contained">
              {editingTask ? 'Update' : 'Create'}
            </Button>
          </DialogActions>
        </form>
      </Dialog>
    </Box>
  );
}

export default Tasks;


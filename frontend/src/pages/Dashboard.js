import React, { useState, useEffect } from 'react';
import {
  Box,
  Grid,
  Card,
  CardContent,
  Typography,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Chip,
  CircularProgress,
  Alert,
} from '@mui/material';
import {
  Work as WorkflowIcon,
  Assignment as TaskIcon,
  CheckCircle as ApprovalIcon,
  People as UsersIcon,
} from '@mui/icons-material';
import { useAuth } from '../context/AuthContext';
import * as workflowService from '../services/workflowService';
import * as taskService from '../services/taskService';
import * as approvalService from '../services/approvalService';

function Dashboard() {
  const { user } = useAuth();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [stats, setStats] = useState({
    totalWorkflows: 0,
    myTasks: 0,
    pendingApprovals: 0,
    totalUsers: 0,
  });
  const [recentTasks, setRecentTasks] = useState([]);
  const [recentApprovals, setRecentApprovals] = useState([]);

  useEffect(() => {
    loadDashboardData();
  }, []);

  const loadDashboardData = async () => {
    try {
      setLoading(true);
      
      // Load user-specific data
      const [workflows, tasks, approvals] = await Promise.all([
        workflowService.getWorkflows(),
        taskService.getTasksByUser(user.userId),
        approvalService.getApprovalsByUser(user.userId),
      ]);

      // Calculate statistics
      const myPendingTasks = tasks.filter(task => task.status === 'Pending' || task.status === 'In Progress');
      const myPendingApprovals = approvals.filter(approval => approval.approvalStatus === 'Pending');

      setStats({
        totalWorkflows: workflows.length,
        myTasks: myPendingTasks.length,
        pendingApprovals: myPendingApprovals.length,
        totalUsers: 3, // We'll update this when user management is implemented
      });

      // Set recent tasks and approvals
      setRecentTasks(tasks.slice(0, 5));
      setRecentApprovals(approvals.slice(0, 5));

    } catch (error) {
      console.error('Error loading dashboard data:', error);
      setError('Failed to load dashboard data');
    } finally {
      setLoading(false);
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

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <CircularProgress />
      </Box>
    );
  }

  if (error) {
    return <Alert severity="error">{error}</Alert>;
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Welcome back, {user.username}!
      </Typography>
      <Typography variant="body1" color="textSecondary" sx={{ mb: 4 }}>
        Here's an overview of your workflow activities
      </Typography>

      {/* Statistics Cards */}
      <Grid container spacing={3} sx={{ mb: 4 }}>
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <WorkflowIcon color="primary" sx={{ fontSize: 40, mr: 2 }} />
                <Box>
                  <Typography variant="h4">{stats.totalWorkflows}</Typography>
                  <Typography variant="body2" color="textSecondary">
                    Total Workflows
                  </Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <TaskIcon color="warning" sx={{ fontSize: 40, mr: 2 }} />
                <Box>
                  <Typography variant="h4">{stats.myTasks}</Typography>
                  <Typography variant="body2" color="textSecondary">
                    My Tasks
                  </Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <ApprovalIcon color="success" sx={{ fontSize: 40, mr: 2 }} />
                <Box>
                  <Typography variant="h4">{stats.pendingApprovals}</Typography>
                  <Typography variant="body2" color="textSecondary">
                    Pending Approvals
                  </Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Box display="flex" alignItems="center">
                <UsersIcon color="info" sx={{ fontSize: 40, mr: 2 }} />
                <Box>
                  <Typography variant="h4">{stats.totalUsers}</Typography>
                  <Typography variant="body2" color="textSecondary">
                    Total Users
                  </Typography>
                </Box>
              </Box>
            </CardContent>
          </Card>
        </Grid>
      </Grid>

      {/* Recent Activities */}
      <Grid container spacing={3}>
        <Grid item xs={12} lg={6}>
          <Paper sx={{ p: 3 }}>
            <Typography variant="h6" gutterBottom>
              Recent Tasks
            </Typography>
            <TableContainer>
              <Table size="small">
                <TableHead>
                  <TableRow>
                    <TableCell>Task Name</TableCell>
                    <TableCell>Workflow</TableCell>
                    <TableCell>Status</TableCell>
                    <TableCell>Due Date</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {recentTasks.map((task) => (
                    <TableRow key={task.taskId}>
                      <TableCell>{task.taskName}</TableCell>
                      <TableCell>{task.workflowName || 'N/A'}</TableCell>
                      <TableCell>
                        <Chip
                          label={task.status}
                          color={getStatusColor(task.status)}
                          size="small"
                        />
                      </TableCell>
                      <TableCell>
                        {task.dueDate ? new Date(task.dueDate).toLocaleDateString() : 'N/A'}
                      </TableCell>
                    </TableRow>
                  ))}
                  {recentTasks.length === 0 && (
                    <TableRow>
                      <TableCell colSpan={4} align="center">
                        No recent tasks found
                      </TableCell>
                    </TableRow>
                  )}
                </TableBody>
              </Table>
            </TableContainer>
          </Paper>
        </Grid>

        <Grid item xs={12} lg={6}>
          <Paper sx={{ p: 3 }}>
            <Typography variant="h6" gutterBottom>
              Recent Approvals
            </Typography>
            <TableContainer>
              <Table size="small">
                <TableHead>
                  <TableRow>
                    <TableCell>Task</TableCell>
                    <TableCell>Status</TableCell>
                    <TableCell>Comments</TableCell>
                    <TableCell>Date</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {recentApprovals.map((approval) => (
                    <TableRow key={approval.approvalId}>
                      <TableCell>{approval.taskName || 'N/A'}</TableCell>
                      <TableCell>
                        <Chip
                          label={approval.approvalStatus}
                          color={approval.approvalStatus === 'Approved' ? 'success' : 'error'}
                          size="small"
                        />
                      </TableCell>
                      <TableCell>
                        {approval.comments ? approval.comments.substring(0, 30) + '...' : 'N/A'}
                      </TableCell>
                      <TableCell>
                        {approval.approvedAt ? new Date(approval.approvedAt).toLocaleDateString() : 'N/A'}
                      </TableCell>
                    </TableRow>
                  ))}
                  {recentApprovals.length === 0 && (
                    <TableRow>
                      <TableCell colSpan={4} align="center">
                        No recent approvals found
                      </TableCell>
                    </TableRow>
                  )}
                </TableBody>
              </Table>
            </TableContainer>
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
}

export default Dashboard;


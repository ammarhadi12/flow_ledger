import React, { useState, useEffect } from 'react';
import {
  Box,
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
  Chip,
  CircularProgress,
  Alert,
  TextField,
  InputAdornment,
} from '@mui/material';
import {
  Search as SearchIcon,
  History as HistoryIcon,
} from '@mui/icons-material';
import { useAuth } from '../context/AuthContext';

function AuditLogs() {
  const { user: currentUser } = useAuth();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [auditLogs, setAuditLogs] = useState([]);
  const [searchTerm, setSearchTerm] = useState('');

  useEffect(() => {
    if (currentUser?.role === 'Admin') {
      loadAuditLogs();
    }
  }, [currentUser]);

  const loadAuditLogs = async () => {
    try {
      setLoading(true);
      // In real implementation, this would call auditLogService.getAuditLogs()
      // For demo purposes, we'll simulate audit log data
      const mockAuditLogs = [
        {
          logId: 1,
          entityName: 'User',
          entityId: 1,
          action: 'CREATE',
          performedBy: 1,
          performedByUsername: 'admin_user',
          performedAt: '2023-12-25T10:30:00',
        },
        {
          logId: 2,
          entityName: 'Workflow',
          entityId: 1,
          action: 'CREATE',
          performedBy: 2,
          performedByUsername: 'manager_user',
          performedAt: '2023-12-25T11:00:00',
        },
        {
          logId: 3,
          entityName: 'Task',
          entityId: 1,
          action: 'UPDATE',
          performedBy: 3,
          performedByUsername: 'employee_user',
          performedAt: '2023-12-25T11:30:00',
        },
        {
          logId: 4,
          entityName: 'Approval',
          entityId: 1,
          action: 'APPROVE',
          performedBy: 2,
          performedByUsername: 'manager_user',
          performedAt: '2023-12-25T12:00:00',
        },
        {
          logId: 5,
          entityName: 'User',
          entityId: 2,
          action: 'UPDATE',
          performedBy: 1,
          performedByUsername: 'admin_user',
          performedAt: '2023-12-25T12:30:00',
        },
        {
          logId: 6,
          entityName: 'Workflow',
          entityId: 1,
          action: 'DELETE',
          performedBy: 1,
          performedByUsername: 'admin_user',
          performedAt: '2023-12-25T13:00:00',
        },
      ];
      setAuditLogs(mockAuditLogs);
    } catch (error) {
      console.error('Error loading audit logs:', error);
      setError('Failed to load audit logs');
    } finally {
      setLoading(false);
    }
  };

  const getActionColor = (action) => {
    switch (action) {
      case 'CREATE':
        return 'success';
      case 'UPDATE':
        return 'warning';
      case 'DELETE':
        return 'error';
      case 'APPROVE':
        return 'info';
      case 'REJECT':
        return 'error';
      default:
        return 'default';
    }
  };

  const getEntityColor = (entityName) => {
    switch (entityName) {
      case 'User':
        return 'primary';
      case 'Workflow':
        return 'secondary';
      case 'Task':
        return 'warning';
      case 'Approval':
        return 'success';
      default:
        return 'default';
    }
  };

  const filteredAuditLogs = auditLogs.filter(log =>
    log.entityName.toLowerCase().includes(searchTerm.toLowerCase()) ||
    log.action.toLowerCase().includes(searchTerm.toLowerCase()) ||
    log.performedByUsername.toLowerCase().includes(searchTerm.toLowerCase())
  );

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="400px">
        <CircularProgress />
      </Box>
    );
  }

  if (currentUser?.role !== 'Admin') {
    return (
      <Alert severity="error">
        Access denied. Admin privileges required.
      </Alert>
    );
  }

  return (
    <Box>
      <Box display="flex" alignItems="center" mb={3}>
        <HistoryIcon sx={{ fontSize: 40, mr: 2, color: 'primary.main' }} />
        <Box>
          <Typography variant="h4">Audit Logs</Typography>
          <Typography variant="body1" color="textSecondary">
            Track all system activities and changes
          </Typography>
        </Box>
      </Box>

      {error && (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      )}

      <Card sx={{ mb: 3 }}>
        <CardContent>
          <TextField
            fullWidth
            placeholder="Search audit logs..."
            value={searchTerm}
            onChange={(e) => setSearchTerm(e.target.value)}
            InputProps={{
              startAdornment: (
                <InputAdornment position="start">
                  <SearchIcon />
                </InputAdornment>
              ),
            }}
          />
        </CardContent>
      </Card>

      <Card>
        <CardContent>
          <TableContainer>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>Timestamp</TableCell>
                  <TableCell>Entity</TableCell>
                  <TableCell>Entity ID</TableCell>
                  <TableCell>Action</TableCell>
                  <TableCell>Performed By</TableCell>
                  <TableCell>Details</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {filteredAuditLogs.map((log) => (
                  <TableRow key={log.logId}>
                    <TableCell>
                      {log.performedAt ? new Date(log.performedAt).toLocaleString() : 'N/A'}
                    </TableCell>
                    <TableCell>
                      <Chip
                        label={log.entityName}
                        color={getEntityColor(log.entityName)}
                        size="small"
                      />
                    </TableCell>
                    <TableCell>
                      <Typography variant="body2" color="textSecondary">
                        {log.entityId}
                      </Typography>
                    </TableCell>
                    <TableCell>
                      <Chip
                        label={log.action}
                        color={getActionColor(log.action)}
                        size="small"
                        variant="outlined"
                      />
                    </TableCell>
                    <TableCell>
                      <Typography variant="subtitle2">
                        {log.performedByUsername}
                      </Typography>
                    </TableCell>
                    <TableCell>
                      <Typography variant="body2" color="textSecondary">
                        {log.action} operation performed on {log.entityName} #{log.entityId}
                      </Typography>
                    </TableCell>
                  </TableRow>
                ))}
                {filteredAuditLogs.length === 0 && (
                  <TableRow>
                    <TableCell colSpan={6} align="center">
                      {searchTerm ? 'No audit logs found matching your search' : 'No audit logs found'}
                    </TableCell>
                  </TableRow>
                )}
              </TableBody>
            </Table>
          </TableContainer>
        </CardContent>
      </Card>

      <Box mt={3}>
        <Typography variant="body2" color="textSecondary">
          Total records: {filteredAuditLogs.length} of {auditLogs.length}
        </Typography>
      </Box>
    </Box>
  );
}

export default AuditLogs;


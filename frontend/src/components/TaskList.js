import { useEffect, useState } from 'react';
import {
    Table, TableBody, TableCell, TableContainer,
    TableHead, TableRow, Paper, TableFooter, TablePagination,
    Button, TextField, Select, MenuItem, Box
} from '@mui/material';
import { fetchTasks, updateStatus, fetchProjects } from '../api';
import Spinner from './Spinner';

export default function TaskList() {

    const [tasksPage, setTasksPage] = useState(null);
    const [page, setPage] = useState(0);
    const [rowsPerPage, setRowsPerPage] = useState(10);
    const [projectId, setProjectId] = useState('1');
    const [projects, setProjects] = useState([]);
    const [loading, setLoading] = useState(false);
    const [sortBy, setSortBy] = useState('priority');
    const [startDate, setStartDate] = useState('');
    const [endDate, setEndDate] = useState('');

    useEffect(async () => {
        try {
            const res = await fetchProjects();
            setProjects(res);
        } catch(e) {
            setProjects([]);
        }
    }, []);

    useEffect(() => {
        load();
    }, [page, rowsPerPage, projectId, sortBy, startDate, endDate]);

    const load = async () => {
        setLoading(true);
        try {
            const res = await fetchTasks({
                projectId: Number(projectId),
                page,
                size: rowsPerPage,
                startDate: startDate || undefined,
                endDate: endDate || undefined,
                sortBy
            });
            setTasksPage(res);
        } catch (e) {
            setTasksPage(null);
        } finally {
            setLoading(false);
        }
    };

    const changeStatus = async (id, status) => {
        await updateStatus(id, status);
        load();
    };

    if (loading) {
        return <Spinner />;
    }

    if (!tasksPage) {
        return <div>No tasks yet (or error)</div>;
    }

    return (
        <Box>
            <Box display="flex" gap={2} mb={2}>
                <Select
                    value={projectId}
                    onChange={e => { setProjectId(e.target.value); setPage(0); }}>
                    {projects.map(p => <MenuItem key={p.id} value={String(p.id)}>{p.name}</MenuItem>)}
                </Select>
                <TextField
                    type="date"
                    InputLabelProps={{ shrink: true }}
                    value={startDate}
                    onChange={e => setStartDate(e.target.value)} />
                <TextField
                    type="date"
                    InputLabelProps={{ shrink: true }}
                    value={endDate}
                    onChange={e => setEndDate(e.target.value)} />
                <Select value={sortBy} onChange={e => setSortBy(e.target.value)}>
                    <MenuItem value="priority">Priority</MenuItem>
                    <MenuItem value="dueDate">Due Date</MenuItem>
                </Select>
                <Button variant="outlined" onClick={() => load()}>Refresh</Button>
            </Box>
            <TableContainer component={Paper}>
                <Table>
                    <TableHead>
                        <TableRow>
                            <TableCell>ID</TableCell>
                            <TableCell>Name</TableCell>
                            <TableCell>Priority</TableCell>
                            <TableCell>Due</TableCell>
                            <TableCell>Assignee</TableCell>
                            <TableCell>Status</TableCell>
                            <TableCell>Actions</TableCell>
                        </TableRow>
                    </TableHead>
                    <TableBody>
                        {tasksPage.content.map(t => (
                            <TableRow key={t.id}>
                                <TableCell>{t.id}</TableCell>
                                <TableCell>{t.name}</TableCell>
                                <TableCell>{t.priority}</TableCell>
                                <TableCell>{t.dueDate}</TableCell>
                                <TableCell>{t.assignee}</TableCell>
                                <TableCell>{t.status}</TableCell>
                                <TableCell>
                                    <Button size="small" onClick={() => changeStatus(t.id, 'IN_PROGRESS')}>Start</Button>
                                    <Button size="small" onClick={() => changeStatus(t.id, 'COMPLETED')}>Complete</Button>
                                </TableCell>
                            </TableRow>
                        ))}
                    </TableBody>
                    <TableFooter>
                        <TableRow>
                            <TablePagination
                                count={tasksPage.totalElements}
                                page={page}
                                onPageChange={(e, newPage) => setPage(newPage)}
                                rowsPerPage={rowsPerPage}
                                onRowsPerPageChange={e => {
                                setRowsPerPage(parseInt(e.target.value, 10)); setPage(0); }} />
                        </TableRow>
                    </TableFooter>
                </Table>
            </TableContainer>
        </Box>
    );
}

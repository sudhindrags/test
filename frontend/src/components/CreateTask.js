import { useEffect, useState } from 'react';
import {
    TextField, Button, MenuItem, Select,
    InputLabel, FormControl, Box
} from '@mui/material';
import { createTask, fetchProjects } from '../api';

export default function CreateTask() {
        
    const [projects, setProjects] = useState([]);
    const [form, setForm] = useState({
        name: '',
        priority: 3,
        dueDate: '',
        assignee: '',
        projectId: ''
    });
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    useEffect(async () => {
        try {
            const res = await fetchProjects();
            setProjects(res);
        } catch(e) {
            setProjects([]);
        }
    }, []);

    const submit = async () => {
        setLoading(true);
        setError(null);
        try {
            const payload = {
                ...form,
                priority: Number(form.priority),
                dueDate: form.dueDate,
                projectId: Number(form.projectId)
            };
            await createTask(payload);
            setForm({
                name: '',
                priority: 3,
                dueDate: '',
                assignee: '',
                projectId: ''
            });
            window.location.reload();
        } catch (e) {
            setError(e.message || 'Failed');
        } finally {
            setLoading(false);
        }
    };

    return (
        <Box>
            <TextField
                label="Name"
                fullWidth
                margin="normal"
                value={form.name}
                onChange={e => setForm({...form, name: e.target.value})} />
            <TextField
                label="Assignee (email)"
                fullWidth
                margin="normal"
                value={form.assignee}
                onChange={e => setForm({...form, assignee: e.target.value})} />
            <TextField
                label="Due Date"
                type="date"
                fullWidth
                margin="normal"
                InputLabelProps={{ shrink: true }}
                value={form.dueDate}
                onChange={e => setForm({...form, dueDate: e.target.value})} />
            <TextField
                label="Priority (1-5)"
                type="number"
                fullWidth
                margin="normal"
                value={form.priority}
                onChange={e => setForm({...form, priority: e.target.value})} />
            <FormControl fullWidth margin="normal">
                <InputLabel>Project</InputLabel>
                <Select
                    value={form.projectId}
                    label="Project"
                    onChange={e => setForm({...form, projectId: e.target.value})}>
                    {projects.map(p => <MenuItem key={p.id} value={p.id}>{p.name}</MenuItem>)}
                </Select>
            </FormControl>
            {error && <div style={{color: 'red'}}>{error}</div>}
            <Button 
                variant="contained"
                onClick={submit}
                disabled={loading}
                sx={{ mt:2 }}>
                Create
            </Button>
        </Box>
    );
}
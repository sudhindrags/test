import axios from 'axios';

const api = axios.create({
    baseURL: process.env.REACT_APP_API_URL,
    timeout: 10000,
});

export async function createTask(payload) {
    const res = await api.post('/tasks', payload);
    return res.data;
}

export async function fetchTasks({
    projectId,
    page = 0,
    size = 10,
    startDate,
    endDate,
    sortBy = 'priority'
}) {
    const params = { projectId, page, size, sortBy };
    if (startDate) {
        params.startDate = startDate;
    }
    if (endDate) {
        params.endDate = endDate;
    }
    const res = await api.get('/tasks', { params });
    return res.data;
}

export async function updateStatus(taskId, status) {
    const res = await api.patch(
        `/tasks/${taskId}/status`, null, { params: { status } }
    );
    return res.data;
}

export async function fetchProjects() {
    const res = await api.get('/projects');
    return res.data;
}

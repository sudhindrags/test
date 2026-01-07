import { Container, Grid, Typography, Paper } from '@mui/material';
import CreateTask from './components/CreateTask';
import TaskList from './components/TaskList';

export default function App() {
    return (
        <Container sx={{ mt: 4 }}>
            <Typography variant="h4" gutterBottom>Project Management Tool</Typography>
            <Grid container spacing={2}>
                <Grid item xs={12} md={4}>
                    <Paper sx={{ p: 2 }}>
                        <CreateTask />
                    </Paper>
                </Grid>
                <Grid item xs={12} md={8}>
                    <Paper sx={{ p: 2 }}>
                        <TaskList />
                    </Paper>
                </Grid>
            </Grid>
        </Container>
    );
}

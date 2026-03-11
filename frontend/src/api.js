import axios from 'axios';
const api = axios.create({ baseURL: process.env.REACT_APP_API_BASE || 'http://localhost:8080/api/v1.0/blogsite' });
export default api;

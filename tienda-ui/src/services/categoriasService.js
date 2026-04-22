// services/categoriesService.js
import axios from 'axios';

const API_URL = 'http://localhost:8080/api/categorias';

export const getCategorias = () => axios.get(API_URL);
export const createCategoria = (data) => axios.post(API_URL, data);
export const updateCategoria = (id, data) => axios.put(`${API_URL}/${id}`, data);
export const deleteCategoria = (id) => axios.delete(`${API_URL}/${id}`);
// src/services/productoService.js
import axios from 'axios';

const API_URL = 'http://localhost:8080/api/productos';

export const getProductos = () => axios.get(API_URL);
export const createProducto = (data) => axios.post(API_URL, data);
export const updateProducto = (id, data) => axios.put(`${API_URL}/${id}`, data);
export const deleteProducto = (id) => axios.delete(`${API_URL}/${id}`);
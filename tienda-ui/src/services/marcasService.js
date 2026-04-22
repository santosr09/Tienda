// services/marcasService.js
import axios from 'axios';

const API_URL = 'http://localhost:8080/api/marcas';

export const getMarcas = () => axios.get(API_URL);
export const createMarca = (data) => axios.post(API_URL, data);
export const updateMarca = (id, data) => axios.put(`${API_URL}/${id}`, data);
export const deleteMarca = (id) => axios.delete(`${API_URL}/${id}`);
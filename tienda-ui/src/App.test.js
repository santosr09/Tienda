// tests/api/marcasService.test.js
import axios from 'axios';

describe('tienda-core API Integration Tests', () => {
  const API_URL = 'http://localhost:8080/api/marcas';

  it('should fetch all brands successfully', async () => {
    const response = await axios.get(API_URL);
    expect(response.status).toBe(200);
    expect(Array.isArray(response.data)).toBe(true);
  });

  it('should create a new brand successfully', async () => {
    const newBrand = { nombre: 'New Brand' };
    const response = await axios.post(API_URL, newBrand);
    expect(response.status).toBe(201);
    expect(response.data).toHaveProperty('id');
    expect(response.data.nombre).toBe(newBrand.nombre);
  });

  it('should update an existing brand successfully', async () => {
    const updatedBrand = { nombre: 'Updated Brand' };
    const brandId = 1; // Replace with a valid ID
    const response = await axios.put(`${API_URL}/${brandId}`, updatedBrand);
    expect(response.status).toBe(200);
    expect(response.data.nombre).toBe(updatedBrand.nombre);
  });

  it('should delete a brand successfully', async () => {
    const brandId = 1; // Replace with a valid ID
    const response = await axios.delete(`${API_URL}/${brandId}`);
    expect(response.status).toBe(204);
  });
});
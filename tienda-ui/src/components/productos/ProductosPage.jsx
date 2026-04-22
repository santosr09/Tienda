import React, { useState, useEffect } from 'react';
import { getProductos, createProducto, updateProducto, deleteProducto } from '../../services/productoService';
import ProductosList from './ProductosList';
import ProductoForm from './ProductoForm';
import { Button } from '@mui/material';

const ProductosPage = () => {
  const [productos, setProductos] = useState([]);
  const [formData, setFormData] = useState({
    id: '',
    clave: '',
    claveAlterna: '',
    categoria: null,
    marca: null,
    descripcion: '',
    unidadBase: '',
    status: 1,
  });
  const [open, setOpen] = useState(false);

  useEffect(() => {
    fetchProductos();
  }, []);

  const fetchProductos = async () => {
    const response = await getProductos();
    setProductos(response.data);
  };

  const handleOpen = () => setOpen(true);
  const handleClose = () => {
    setOpen(false);
    setFormData({
      id: '',
      clave: '',
      claveAlterna: '',
      categoria: null,
      marca: null,
      descripcion: '',
      unidadBase: '',
      status: 1,
    });
  };

  const handleSubmit = async () => {
    if (formData.id) {
      await updateProducto(formData.id, formData);
    } else {
      await createProducto(formData);
    }
    fetchProductos();
    handleClose();
  };

  const handleEdit = (producto) => {
    setFormData(producto);
    handleOpen();
  };

  const handleDelete = async (id) => {
    await deleteProducto(id);
    fetchProductos();
  };

  return (
    <div>
      <Button onClick={handleOpen}>Nuevo Producto</Button>
      <ProductosList productos={productos} onEdit={handleEdit} onDelete={handleDelete} />
      <ProductoForm open={open} onClose={handleClose} onSubmit={handleSubmit} formData={formData} setFormData={setFormData} />
    </div>
  );
};

export default ProductosPage;
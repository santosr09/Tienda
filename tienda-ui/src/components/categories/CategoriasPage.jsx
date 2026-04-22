import React, { useState, useEffect } from 'react';
import { getCategorias, createCategoria, updateCategoria, deleteCategoria } from '../../services/categoriasService';
import CategoriasList from './CategoriasList';
import CategoriaForm from './CategoriaForm';
import { Button } from '@mui/material';

const CategoriasPage = () => {
  const [categorias, setCategorias] = useState([]);
  const [formData, setFormData] = useState({ id: '', descripcionLarga: '' });
  const [open, setOpen] = useState(false);

  useEffect(() => {
    fetchCategorias();
  }, []);

  const fetchCategorias = async () => {
    const response = await getCategorias();
    setCategorias(response.data);
  };

  const handleOpen = () => setOpen(true);
  const handleClose = () => {
    setOpen(false);
    setFormData({ id: '', descripcionLarga: '' });
  };

  const handleSubmit = async () => {
    if (formData.id) {
      await updateCategoria(formData.id, formData);
    } else {
      await createCategoria(formData);
    }
    fetchCategorias();
    handleClose();
  };

  const handleEdit = (categoria) => {
    setFormData(categoria);
    handleOpen();
  };

  const handleDelete = async (id) => {
    await deleteCategoria(id);
    fetchCategorias();
  };

  return (
    <div>
      <Button onClick={handleOpen}>Nueva Categoria</Button>
      <CategoriasList categorias={categorias} onEdit={handleEdit} onDelete={handleDelete} />
      <CategoriaForm open={open} onClose={handleClose} onSubmit={handleSubmit} formData={formData} setFormData={setFormData} />
    </div>
  );
};

export default CategoriasPage;
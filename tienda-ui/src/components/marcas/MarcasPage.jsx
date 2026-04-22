import React, { useState, useEffect } from 'react';
import { getMarcas, createMarca, updateMarca, deleteMarca } from '../../services/marcasService';
import MarcasList from './MarcasList';
import MarcaForm from './MarcaForm';
import { Button } from '@mui/material';

const MarcasPage = () => {
  const [marcas, setMarcas] = useState([]);
  const [formData, setFormData] = useState({ id: '', descripcion: '', status: '' });
  const [open, setOpen] = useState(false);

  useEffect(() => {
    fetchMarcas();
  }, []);

  const fetchMarcas = async () => {
    const response = await getMarcas();
    setMarcas(response.data);
  };

  const handleOpen = () => setOpen(true);
  const handleClose = () => {
    setOpen(false);
    setFormData({ id: '', descripcion: '', status: '' });
  };

  const handleSubmit = async () => {
    if (formData.id) {
      await updateMarca(formData.id, formData);
    } else {
      await createMarca(formData);
    }
    fetchMarcas();
    handleClose();
  };

  const handleEdit = (marca) => {
    setFormData(marca);
    handleOpen();
  };

  const handleDelete = async (id) => {
    await deleteMarca(id);
    fetchMarcas();
  };

  return (
    <div>
      <Button onClick={handleOpen}>Nueva Marca</Button>
      <MarcasList marcas={marcas} onEdit={handleEdit} onDelete={handleDelete} />
      <MarcaForm open={open} onClose={handleClose} onSubmit={handleSubmit} formData={formData} setFormData={setFormData} />
    </div>
  );
};

export default MarcasPage;
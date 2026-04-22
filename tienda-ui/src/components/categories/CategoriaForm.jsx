import React from 'react';
import { Dialog, DialogActions, DialogContent, DialogTitle, TextField, Button } from '@mui/material';

const CategoriaForm = ({ open, onClose, onSubmit, formData, setFormData }) => {
  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  return (
    <Dialog open={open} onClose={onClose}>
      <DialogTitle>{formData.id ? 'Editar Categoria' : 'Nueva Categoria'}</DialogTitle>
      <DialogContent>
        <TextField
          label="ID"
          value={formData.id}
          name="id"
          fullWidth
          margin="dense"
          disabled
        />
        <TextField
          label="Descripcion Larga"
          value={formData.descripcionLarga}
          name="descripcionLarga"
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
        <TextField
          label="Descripcion Corta"
          value={formData.descripcionCorta}
          name="descripcionCorta"
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
        <TextField
          label="Status"
          value={formData.status}
          name="status"
          onChange={handleChange}
          fullWidth
          margin="dense"
          type="number"
        />
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancel</Button>
        <Button onClick={onSubmit}>Save</Button>
      </DialogActions>
    </Dialog>
  );
};

export default CategoriaForm;
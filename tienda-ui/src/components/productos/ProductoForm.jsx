import React, { useEffect, useState } from 'react';
import { Dialog, DialogActions, DialogContent, DialogTitle, TextField, Button, Autocomplete } from '@mui/material';
import { getMarcas } from '../../services/marcasService';
import { getCategorias } from '../../services/categoriasService';

const ProductoForm = ({ open, onClose, onSubmit, formData, setFormData }) => {
  const [marcas, setMarcas] = useState([]);
  const [categorias, setCategorias] = useState([]);

  useEffect(() => {
    const fetchData = async () => {
      const marcasResponse = await getMarcas();
      const categoriasResponse = await getCategorias();
      setMarcas(marcasResponse.data);
      setCategorias(categoriasResponse.data);
    };
    fetchData();
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData({ ...formData, [name]: value });
  };

  const handleClaveBlur = () => {
    if (!formData.claveAlterna) {
      setFormData({ ...formData, claveAlterna: formData.clave });
    }
    document.getElementById('descripcion').focus();
  };

  const handleAutocompleteChange = (name, value) => {
    setFormData({ ...formData, [name]: value });
  };

  return (
    <Dialog open={open} onClose={onClose}>
      <DialogTitle>{formData.id ? 'Editar Producto' : 'Nuevo Producto'}</DialogTitle>
      <DialogContent>
        <TextField
          label="Clave"
          name="clave"
          value={formData.clave}
          onChange={handleChange}
          onBlur={handleClaveBlur}
          fullWidth
          margin="dense"
        />
        <TextField
          label="Clave Alterna"
          name="claveAlterna"
          value={formData.claveAlterna}
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
        <TextField
          id="descripcion"
          label="Descripción"
          name="descripcion"
          value={formData.descripcion}
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
        <TextField
          label="Unidad Base"
          name="unidadBase"
          value={formData.unidadBase || 'PIEZA'}
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
        <Autocomplete
          options={marcas}
          getOptionLabel={(option) => option.descripcion || ''}
          value={marcas.find((marca) => marca.id === formData.marca) || null}
          onChange={(event, newValue) => handleAutocompleteChange('marca', newValue ? newValue.id : '')}
          renderInput={(params) => (
            <TextField {...params} label="Marca" fullWidth margin="dense" />
          )}
        />
        <Autocomplete
          options={categorias}
          getOptionLabel={(option) => option.descripcionLarga || ''}
          value={categorias.find((categoria) => categoria.id === formData.categoria) || null}
          onChange={(event, newValue) => handleAutocompleteChange('categoria', newValue ? newValue.id : '')}
          renderInput={(params) => (
            <TextField {...params} label="Categoría" fullWidth margin="dense" />
          )}
        />
        <TextField
          label="Status"
          name="status"
          type="number"
          value={formData.status}
          onChange={handleChange}
          fullWidth
          margin="dense"
        />
      </DialogContent>
      <DialogActions>
        <Button onClick={onClose}>Cancelar</Button>
        <Button onClick={onSubmit}>Guardar</Button>
      </DialogActions>
    </Dialog>
  );
};

export default ProductoForm;
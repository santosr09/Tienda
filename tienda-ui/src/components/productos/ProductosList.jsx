import React from 'react';
import { Button } from '@mui/material';

const ProductosList = ({ productos, onEdit, onDelete }) => {
  return (
    <div>
      <h2>Lista de Productos</h2>
      <ul>
        {productos.map((producto) => (
          <li key={producto.id}>
            {producto.descripcion} - {producto.clave}
            <Button onClick={() => onEdit(producto)}>Editar</Button>
            <Button onClick={() => onDelete(producto.id)}>Eliminar</Button>
          </li>
        ))}
      </ul>
    </div>
  );
};

export default ProductosList;
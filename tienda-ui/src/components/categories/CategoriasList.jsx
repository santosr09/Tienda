import React from 'react';
import { Table, TableBody, TableCell, TableHead, TableRow, Button } from '@mui/material';

const CategoriasList = ({ categorias, onEdit, onDelete }) => (
  <Table>
    <TableHead>
      <TableRow>
        <TableCell>ID</TableCell>
        <TableCell>Descripcion Larga</TableCell>
        <TableCell>Descripcion Corta</TableCell>
        <TableCell>Status</TableCell>
        <TableCell>Actions</TableCell>
      </TableRow>
    </TableHead>
    <TableBody>
      {categorias.map((categoria) => (
        <TableRow key={categoria.id}>
          <TableCell>{categoria.id}</TableCell>
          <TableCell>{categoria.descripcionLarga}</TableCell>
          <TableCell>{categoria.descripcionCorta}</TableCell>
          <TableCell>{categoria.status}</TableCell>
          <TableCell>
            <Button onClick={() => onEdit(categoria)}>Edit</Button>
            <Button onClick={() => onDelete(categoria.id)}>Delete</Button>
          </TableCell>
        </TableRow>
      ))}
    </TableBody>
  </Table>
);

export default CategoriasList;
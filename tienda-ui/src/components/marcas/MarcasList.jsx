import React from 'react';
import { Table, TableBody, TableCell, TableHead, TableRow, Button } from '@mui/material';

const MarcasList = ({ marcas, onEdit, onDelete }) => (
  <Table>
    <TableHead>
      <TableRow>
        <TableCell>ID</TableCell>
        <TableCell>Descripcion</TableCell>
        <TableCell>Status</TableCell>
        <TableCell>Actions</TableCell>
      </TableRow>
    </TableHead>
    <TableBody>
      {marcas.map((marca) => (
        <TableRow key={marca.id}>
          <TableCell>{marca.id}</TableCell>
          <TableCell>{marca.descripcion}</TableCell>
          <TableCell>{marca.status}</TableCell>
          <TableCell>
            <Button onClick={() => onEdit(marca)}>Edit</Button>
            <Button onClick={() => onDelete(marca.id)}>Delete</Button>
          </TableCell>
        </TableRow>
      ))}
    </TableBody>
  </Table>
);

export default MarcasList;
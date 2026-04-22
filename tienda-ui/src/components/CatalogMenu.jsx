import React, { useState } from 'react';
import { Accordion, AccordionSummary, AccordionDetails, Typography } from '@mui/material';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import CategoriasPage from './categories/CategoriasPage';
import MarcasPage from './marcas/MarcasPage';
import ProductosPage from './productos/ProductosPage';

const CatalogMenu = () => {
  const [expanded, setExpanded] = useState(false);

  const handleChange = (panel) => (event, isExpanded) => {
    setExpanded(isExpanded ? panel : false);
  };

  return (
    <div style={{ width: '80%', margin: '0 auto', marginTop: '20px' }}>
        <Accordion expanded={expanded === 'productos'} onChange={handleChange('productos')}>
          <AccordionSummary expandIcon={<ExpandMoreIcon />}>
            <Typography>Catálogo de Productos</Typography>
          </AccordionSummary>
          <AccordionDetails>
            <ProductosPage />
          </AccordionDetails>
        </Accordion>

      <Accordion expanded={expanded === 'categorias'} onChange={handleChange('categorias')}>
        <AccordionSummary expandIcon={<ExpandMoreIcon />}>
          <Typography>Catálogo de Categorías</Typography>
        </AccordionSummary>
        <AccordionDetails>
          <CategoriasPage />
        </AccordionDetails>
      </Accordion>

      <Accordion expanded={expanded === 'marcas'} onChange={handleChange('marcas')}>
        <AccordionSummary expandIcon={<ExpandMoreIcon />}>
          <Typography>Catálogo de Marcas</Typography>
        </AccordionSummary>
        <AccordionDetails>
          <MarcasPage />
        </AccordionDetails>
      </Accordion>
    </div>
  );
};

export default CatalogMenu;
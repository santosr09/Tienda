#!/bin/bash

# URL de la API
API_URL="http://localhost:8080/api/marcas"

# ID de la marca a actualizar
MARCA_ID=15

# Datos actualizados de la marca
UPDATED_DATA='{
  "descripcion": "nueva descripcion",
  "status": 0
}'

# Realizar la solicitud PUT
curl -X PUT "$API_URL/$MARCA_ID" \
  -H "Content-Type: application/json" \
  -d "$UPDATED_DATA"

echo -e "\nMarca con ID $MARCA_ID actualizada."
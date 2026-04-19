#!/bin/bash

# URL de la API
API_URL="http://localhost:8080/api/marcas"

# Archivo CSV con las descripciones
CSV_FILE="marcas.csv"

# Leer el archivo línea por línea
while IFS= read -r descripcion; do
  # Realizar la solicitud POST para cada descripción
  curl -X POST "$API_URL" \
    -H "Content-Type: application/json" \
    -d "{\"descripcion\":\"$descripcion\",\"status\":1}"
  echo -e "\nMarca '$descripcion' insertada."
done < "$CSV_FILE"
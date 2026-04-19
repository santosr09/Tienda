#!/bin/bash

# URL de la API
API_URL="http://localhost:8080/api/categorias"

# Archivo CSV con las descripciones
CSV_FILE="categorias.csv"

# Leer el archivo línea por línea
while IFS=',' read -r descripcion_larga descripcion_corta; do
  # Realizar la solicitud POST para cada categoría
  curl -X POST "$API_URL" \
    -H "Content-Type: application/json" \
    -d "{\"descripcionLarga\":\"$descripcion_larga\",\"descripcionCorta\":\"$descripcion_corta\",\"status\":1}"
  echo -e "\nCategoría '$descripcion_larga' insertada."
done < "$CSV_FILE"
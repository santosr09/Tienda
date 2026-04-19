#!/bin/bash

# URL of the API
API_URL="http://localhost:8080/api/productos"

# CSV file containing product data
CSV_FILE="productos.csv"

# Read the CSV file line by line
while IFS=',' read -r clave clave_alterna id_categoria id_marca descripcion unidad_base status; do
  # Make a POST request for each product
  curl -X POST "$API_URL" \
    -H "Content-Type: application/json" \
    -d "{
          \"clave\": \"$clave\",
          \"claveAlterna\": \"$clave_alterna\",
          \"categoria\": {\"id\": $id_categoria},
          \"marca\": {\"id\": $id_marca},
          \"descripcion\": \"$descripcion\",
          \"unidadBase\": \"$unidad_base\",
          \"status\": $status
        }"
  echo -e "\nProduct '$descripcion' inserted."
done < "$CSV_FILE"
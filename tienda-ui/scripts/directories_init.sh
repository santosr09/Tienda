#!/bin/bash

# Define the base directory
BASE_DIR="/home/jsantos/dev/git/Tienda/tienda-ui"

# Create the folder structure
mkdir -p "$BASE_DIR/src/components"
mkdir -p "$BASE_DIR/src/pages"
mkdir -p "$BASE_DIR/src/services"
mkdir -p "$BASE_DIR/src/assets"
mkdir -p "$BASE_DIR/src/utils"
mkdir -p "$BASE_DIR/public"
mkdir -p "$BASE_DIR/src/styles"

# Print a success message
echo "Folder structure created successfully in $BASE_DIR"
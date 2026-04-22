package com.jsantos.tienda_core.controller;

import com.jsantos.tienda_core.model.dto.ProductoAlmacenDTO;
import com.jsantos.tienda_core.service.ProductoAlmacenService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos-almacen")
public class ProductoAlmacenController {

    private static final Logger logger = LoggerFactory.getLogger(ProductoAlmacenController.class);

    @Autowired
    private ProductoAlmacenService productoAlmacenService;

    @GetMapping
    public List<ProductoAlmacenDTO> getAllProductosAlmacen() {
        logger.info("Fetching all productos almacen");
        return productoAlmacenService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoAlmacenDTO> getProductoAlmacenById(@PathVariable Long id) {
        logger.info("Fetching producto almacen with id: {}", id);
        return productoAlmacenService.findById(id)
                .map(productoAlmacen -> {
                    logger.info("Producto almacen found: {}", productoAlmacen);
                    return ResponseEntity.ok(productoAlmacen);
                })
                .orElseGet(() -> {
                    logger.warn("Producto almacen with id {} not found", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public ProductoAlmacenDTO createProductoAlmacen(@RequestBody ProductoAlmacenDTO productoAlmacen) {
        logger.info("Creating producto almacen: {}", productoAlmacen);
        return productoAlmacenService.save(productoAlmacen);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoAlmacenDTO> updateProductoAlmacen(@PathVariable Long id, @RequestBody ProductoAlmacenDTO productoAlmacen) {
        logger.info("Updating producto almacen with id: {}", id);
        return productoAlmacenService.findById(id)
                .map(existingProductoAlmacen -> {
                    productoAlmacen.setId(id);
                    logger.info("Producto almacen updated: {}", productoAlmacen);
                    return ResponseEntity.ok(productoAlmacenService.save(productoAlmacen));
                })
                .orElseGet(() -> {
                    logger.warn("Producto almacen with id {} not found for update", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductoAlmacen(@PathVariable Long id) {
        logger.info("Deleting producto almacen with id: {}", id);
        if (productoAlmacenService.findById(id).isPresent()) {
            productoAlmacenService.deleteById(id);
            logger.info("Producto almacen with id {} deleted", id);
            return ResponseEntity.noContent().build();
        }
        logger.warn("Producto almacen with id {} not found for deletion", id);
        return ResponseEntity.notFound().build();
    }
}

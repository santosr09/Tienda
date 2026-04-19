package com.jsantos.tienda_core.controller;

import com.jsantos.tienda_core.entity.ProductoAlmacen;
import com.jsantos.tienda_core.service.ProductoAlmacenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos-almacen")
public class ProductoAlmacenController {

    @Autowired
    private ProductoAlmacenService productoAlmacenService;

    @GetMapping
    public List<ProductoAlmacen> getAllProductosAlmacen() {
        return productoAlmacenService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoAlmacen> getProductoAlmacenById(@PathVariable Long id) {
        return productoAlmacenService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ProductoAlmacen createProductoAlmacen(@RequestBody ProductoAlmacen productoAlmacen) {
        return productoAlmacenService.save(productoAlmacen);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoAlmacen> updateProductoAlmacen(@PathVariable Long id, @RequestBody ProductoAlmacen productoAlmacen) {
        return productoAlmacenService.findById(id)
                .map(existingProductoAlmacen -> {
                    productoAlmacen.setId(id);
                    return ResponseEntity.ok(productoAlmacenService.save(productoAlmacen));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductoAlmacen(@PathVariable Long id) {
        if (productoAlmacenService.findById(id).isPresent()) {
            productoAlmacenService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

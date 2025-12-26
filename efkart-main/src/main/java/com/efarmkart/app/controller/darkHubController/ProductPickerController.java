package com.efarmkart.app.controller.darkHubController;

import com.efarmkart.app.model.darkHubModel.ProductPicker;
import com.efarmkart.app.service.darkHubService.ProductDarkHubService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-pickers")
public class ProductPickerController {

    @Autowired
    private ProductDarkHubService productDarkHubService;

    // ✅ Get all product pickers
    @GetMapping
    public ResponseEntity<List<ProductPicker>> getAllPickers() {
        return ResponseEntity.ok(productDarkHubService.getAll());
    }

    // ✅ Get product picker by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductPicker> getById(@PathVariable Long id) {
        return productDarkHubService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Get product picker by Name
    @GetMapping("/name/{name}")
    public ResponseEntity<ProductPicker> getByName(@PathVariable String name) {
        return productDarkHubService.findByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Get product pickers by Shift
    @GetMapping("/shift/{shift}")
    public ResponseEntity<List<ProductPicker>> getByShift(@PathVariable String shift) {
        return ResponseEntity.ok(productDarkHubService.findByShift(shift));
    }

    // ✅ Create a new product picker
    @PostMapping
    public ResponseEntity<ProductPicker> createPicker(@RequestBody ProductPicker picker) {
        return ResponseEntity.ok(productDarkHubService.createProductPicker(picker));
    }

    // ✅ Delete product picker by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePicker(@PathVariable Long id) {
        productDarkHubService.deletePicker(id);
        return ResponseEntity.noContent().build();
    }
}
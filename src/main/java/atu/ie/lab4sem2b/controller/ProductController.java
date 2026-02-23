package atu.ie.lab4sem2b.controller;

import atu.ie.lab4sem2b.model.Product;
import atu.ie.lab4sem2b.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")


public class ProductController {

    private final ProductService ProductService;

    public ProductController(ProductService ProductService) {
        this.ProductService = ProductService;
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(
            @Valid @RequestBody Product product) {

        Product saved = ProductService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        }

        @GetMapping
        public ResponseEntity<List<Product>> getALLProducts() {
        return ResponseEntity.ok(ProductService.getALLProducts());
    }



}


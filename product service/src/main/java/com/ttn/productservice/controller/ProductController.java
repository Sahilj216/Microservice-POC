package com.ttn.productservice.controller;

import com.ttn.productservice.dto.ProductDTO;
import com.ttn.productservice.entities.Product;
import com.ttn.productservice.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping("/product")
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productRepository.findAll());
    }

    @PostMapping("/product")
    public ResponseEntity<String> createProduct(@RequestBody ProductDTO productDTO) {
        Product product = new Product();
        product.setName(productDTO.getName());
        product.setPrice(productDTO.getPrice());
        productRepository.save(product);
        return ResponseEntity.ok(product.getId().toString());
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<ProductDTO> getProductDTO(@PathVariable String id) {
        Product product = productRepository.findById(UUID.fromString(id))
                .orElseThrow(()-> new IllegalArgumentException("Issue"));
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(product.getId().toString());
        productDTO.setName(product.getName());
        productDTO.setPrice(product.getPrice());
        return ResponseEntity.ok(productDTO);
    }

}

package com.example.myapi.controller;

import com.example.myapi.dto.ProductDto;
import com.example.myapi.service.ProductService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Tag(name = "Product", description = "Product CRUD operations")
public class ProductController {

  private final ProductService service;

  @GetMapping
  @Operation(summary = "List all Product records")
  public Page<ProductDto> findAll(Pageable pageable) {
    return service.findAll(pageable);
  }

  @GetMapping("/{id}")
  @Operation(summary = "Find Product by ID")
  public ResponseEntity<ProductDto> findById(@PathVariable UUID id) {
    return service.findById(id)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @PostMapping
  @Operation(summary = "Create a new Product")
  public ResponseEntity<ProductDto> create(@RequestBody ProductDto dto) {
    var created = service.create(dto);
    return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
  }

  @PutMapping("/{id}")
  @Operation(summary = "Update Product by ID")
  public ResponseEntity<ProductDto> update(
      @PathVariable UUID id, @RequestBody ProductDto dto) {
    return service.update(id, dto)
        .map(ResponseEntity::ok)
        .orElse(ResponseEntity.notFound().build());
  }

  @DeleteMapping("/{id}")
  @Operation(summary = "Delete Product by ID")
  public ResponseEntity<Void> delete(@PathVariable UUID id) {
    return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}

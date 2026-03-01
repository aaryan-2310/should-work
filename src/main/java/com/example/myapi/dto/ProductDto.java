package com.example.myapi.dto;

import java.math.BigDecimal;
import java.util.UUID;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {

  private java.util.UUID id;
  private String name;
  private BigDecimal price;
  private Integer stock;
  private java.time.LocalDateTime createdAt;
  private java.time.LocalDateTime updatedAt;
}

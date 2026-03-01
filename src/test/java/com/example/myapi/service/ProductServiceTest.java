package com.example.myapi.service;

import com.example.myapi.domain.Product;
import com.example.myapi.dto.ProductDto;
import com.example.myapi.mapper.ProductMapper;
import com.example.myapi.repository.ProductRepository;
import com.example.myapi.service.ProductService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

  @Mock private ProductRepository repository;
  @Mock private ProductMapper mapper;
  @InjectMocks private ProductService service;

  @Test
  void findAll_returnsMappedDtos() {
    var entity = new Product();
    var dto = new ProductDto();
    when(repository.findAll(any(Pageable.class)))
        .thenReturn(new PageImpl<>(java.util.List.of(entity)));
    when(mapper.toDto(entity)).thenReturn(dto);

    assertThat(service.findAll(PageRequest.of(0, 20)).getContent()).containsExactly(dto);
  }
}

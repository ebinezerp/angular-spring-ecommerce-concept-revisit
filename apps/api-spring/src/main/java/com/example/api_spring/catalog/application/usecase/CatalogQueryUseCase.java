package com.example.api_spring.catalog.application.usecase;

import java.util.List;
import java.util.Optional;
import com.example.api_spring.catalog.application.dto.CategoryDto;
import com.example.api_spring.catalog.application.dto.ProductDetailDto;
import com.example.api_spring.catalog.application.dto.ProductSearchQuery;
import com.example.api_spring.catalog.application.dto.ProductSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CatalogQueryUseCase {
    List<CategoryDto> listActiveCategories();
    Page<ProductSummaryDto> listProducts(ProductSearchQuery criteria, Pageable pageable);
    Optional<ProductDetailDto> getProductBySlug(String slug);
}

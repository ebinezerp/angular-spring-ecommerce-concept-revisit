package com.example.api_spring.catalog.application.port;

import java.util.Optional;
import com.example.api_spring.catalog.application.dto.ProductDetailDto;
import com.example.api_spring.catalog.application.dto.ProductSearchQuery;
import com.example.api_spring.catalog.application.dto.ProductSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProductQueryRepository {
    Page<ProductSummaryDto> searchActiveProducts(ProductSearchQuery criteria, Pageable pageable);
    Optional<ProductDetailDto> findActiveProductBySlug(String slug);
}

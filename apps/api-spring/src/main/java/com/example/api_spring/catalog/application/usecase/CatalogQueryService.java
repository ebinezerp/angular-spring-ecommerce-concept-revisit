package com.example.api_spring.catalog.application.usecase;

import java.util.List;
import java.util.Optional;
import com.example.api_spring.catalog.application.dto.CategoryDto;
import com.example.api_spring.catalog.application.dto.ProductDetailDto;
import com.example.api_spring.catalog.application.dto.ProductSearchQuery;
import com.example.api_spring.catalog.application.dto.ProductSummaryDto;
import com.example.api_spring.catalog.application.port.CategoryQueryRepository;
import com.example.api_spring.catalog.application.port.ProductQueryRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CatalogQueryService implements CatalogQueryUseCase {

    private final CategoryQueryRepository categoryQueryRepository;
    private final ProductQueryRepository productQueryRepository;

    public CatalogQueryService(CategoryQueryRepository categoryQueryRepository, ProductQueryRepository productQueryRepository) {
        this.categoryQueryRepository = categoryQueryRepository;
        this.productQueryRepository = productQueryRepository;
    }

    @Override
    public List<CategoryDto> listActiveCategories() {
        return categoryQueryRepository.findActiveCategoriesOrdered();
    }

    @Override
    public Page<ProductSummaryDto> listProducts(ProductSearchQuery criteria, Pageable pageable) {
        return productQueryRepository.searchActiveProducts(criteria, pageable);
    }

    @Override
    public Optional<ProductDetailDto> getProductBySlug(String slug) {
        return productQueryRepository.findActiveProductBySlug(slug);
    }
}

package com.example.api_spring.catalog.application.port;

import java.util.List;
import com.example.api_spring.catalog.application.dto.CategoryDto;

public interface CategoryQueryRepository {
    List<CategoryDto> findActiveCategoriesOrdered();
}

package com.manish.momentumOS.mapper;


import com.manish.momentumOS.dto.request.CategoryRequest;
import com.manish.momentumOS.dto.response.CategoryResponse;
import com.manish.momentumOS.entity.CategoryEntity;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryEntity toEntity(CategoryRequest request){

        CategoryEntity category = new CategoryEntity();

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setColor(request.getColor());
        category.setIcon(request.getIcon());
        category.setStatus(request.getStatus());

        return category;
    }

    public void updateEntity(CategoryRequest request , CategoryEntity category){

        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setColor(request.getColor());
        category.setIcon(request.getIcon());
        category.setStatus(request.getStatus());
    }

    public CategoryResponse toResponse(CategoryEntity category){

        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .color(category.getColor())
                .icon(category.getIcon())
                .status(category.getStatus())
                .createdAt(category.getCreatedAt())
                .updatedAt(category.getUpdatedAt())
                .build();
    }
}

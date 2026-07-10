package com.manish.momentumOS.services;

import com.manish.momentumOS.dto.request.CategoryRequest;
import com.manish.momentumOS.dto.response.CategoryResponse;
import com.manish.momentumOS.entity.CategoryEntity;
import com.manish.momentumOS.exception.DuplicateResourceException;
import com.manish.momentumOS.mapper.CategoryMapper;
import com.manish.momentumOS.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        log.info("Creating category with name: {}",request.getName());

        //check duplicate category
        if (categoryRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException("Category Already Exists");
        }

        // Converts Request DTO to Entity
        CategoryEntity category = categoryMapper.toEntity(request);

        //save entity
        CategoryEntity savedCategory = categoryRepository.save(category);

        log.info("Category created successfully with ID: {}",savedCategory.getId());

        // Converts Entity to Response DTO
        return categoryMapper.toResponse(savedCategory) ;
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {

        log.info("Updating category with ID: {} , Name: {}",id,request.getName());

        CategoryEntity category = categoryRepository.findById(id)
                        .orElseThrow(()-> new RuntimeException("Category not found"));

        categoryMapper.updateEntity(request,category);

        CategoryEntity updatedCategory = categoryRepository.save(category);

        log.info("Category updated successfully");

        return categoryMapper.toResponse(updatedCategory);

    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {

        log.info("Category deleted with ID: {}",id);
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found"));

        categoryRepository.delete(category);

        log.info("Category deleted successfully");

    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        log.info("Fetching Category  with ID: {}",id);
        CategoryEntity category = categoryRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        log.info("Fetching All Categories ");
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    /**
     * Convert Entity to Response DTO
     */
//    private CategoryResponse mapToResponse(CategoryEntity category) {
//
//        return CategoryResponse.builder()
//                .id(category.getId())
//                .name(category.getName())
//                .description(category.getDescription())
//                .color(category.getColor())
//                .icon(category.getIcon())
//                .status(category.getStatus())
//                .createdAt(category.getCreatedAt())
//                .updatedAt(category.getUpdatedAt())
//                .build();
//    }
}

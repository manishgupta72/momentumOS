package com.manish.momentumOS.controller;

import com.manish.momentumOS.constants.ApiConstant;
import com.manish.momentumOS.dto.request.CategoryRequest;
import com.manish.momentumOS.dto.response.CategoryResponse;
import com.manish.momentumOS.dto.response.TaskResponse;
import com.manish.momentumOS.responses.ApiResponse;
import com.manish.momentumOS.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiConstant.CATEGORY)
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

        @PostMapping
       ResponseEntity<ApiResponse<CategoryResponse>> createCategory(@Valid @RequestBody CategoryRequest request){

            CategoryResponse response = categoryService.createCategory(request);
            ApiResponse<CategoryResponse> apiResponse = ApiResponse.<CategoryResponse>builder()
                    .success(true)
                    .message("Category Created Successfully")
                    .data(response)
                    .build();
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(apiResponse);
        }
    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategories(){

            List<CategoryResponse> response =    categoryService.getAllCategories();

            ApiResponse<List<CategoryResponse>> apiResponse = ApiResponse.<List<CategoryResponse>>builder()
                    .success(true)
                    .message("Fetched All data")
                    .data(response)
                    .build();

            return ResponseEntity.ok(apiResponse);
        }

        @GetMapping("/{id}")
        public ResponseEntity<ApiResponse<CategoryResponse>>  getCategoryById(@PathVariable  Long id){
            CategoryResponse response = categoryService.getCategoryById(id);

            ApiResponse<CategoryResponse> apiResponse = ApiResponse.<CategoryResponse>builder()
                    .success(true)
                    .message("Category fetched successfully")
                    .data(response)
                    .build();

            return ResponseEntity.ok(apiResponse);
        }

    @PostMapping("/{id}")
    ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(@PathVariable Long id , @Valid @RequestBody CategoryRequest request){

        CategoryResponse response = categoryService.updateCategory(id,request);
        ApiResponse<CategoryResponse> apiResponse = ApiResponse.<CategoryResponse>builder()
                .success(true)
                .message("Category updated Successfully")
                .data(response)
                .build();
        return ResponseEntity.ok(apiResponse);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>  deleteCategory(@PathVariable  Long id){
       categoryService.deleteCategory(id);

        ApiResponse<Void> apiResponse = ApiResponse.<Void>builder()
                .success(true)
                .message("Category deleted successfully")
                .data(null)
                .build();

        return ResponseEntity.ok(apiResponse);
    }
}

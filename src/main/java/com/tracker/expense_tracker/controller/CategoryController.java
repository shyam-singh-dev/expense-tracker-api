package com.tracker.expense_tracker.controller;

import com.tracker.expense_tracker.dto.request.CategoryRequest;
import com.tracker.expense_tracker.dto.response.ApiResponse;
import com.tracker.expense_tracker.dto.response.CategoryResponse;
import com.tracker.expense_tracker.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "3. Categories", description = "Category management APIs")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService=categoryService;

    }

    @Operation(summary = "Create new category")
    @PostMapping
    public ResponseEntity<ApiResponse<CategoryResponse>> createCategory(
            @Valid @RequestBody CategoryRequest request) {
        CategoryResponse category = categoryService.createCategory(request);
        return new ResponseEntity<>(
                ApiResponse.success("Category created successfully",category),
                HttpStatus.CREATED);
    }

    @Operation(summary = "Get all categories")
    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategories(){
             List<CategoryResponse> categories = categoryService.getAllCategories();
             return ResponseEntity.ok(
                     ApiResponse.success("Categories fetched ", categories));
      }

    @Operation(summary = "Get category by ID")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getCategoryById(
            @PathVariable Long id) {
        CategoryResponse category =categoryService.getCategoryById(id);
        return ResponseEntity.ok(ApiResponse.success("Category fetched ", category));
    }

}

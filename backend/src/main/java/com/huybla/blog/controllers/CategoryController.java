package com.huybla.blog.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.data.repository.query.ReturnedType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huybla.blog.domain.dto.CategoryDto;
import com.huybla.blog.domain.dto.CreateCategoryRequest;
import com.huybla.blog.domain.entities.Category;
import com.huybla.blog.mapper.CategoryMapper;
import com.huybla.blog.services.CategoryService;

import jakarta.validation.Valid;

/**
 * CategoryController
 */
@RestController
@RequestMapping(path = "/api/v1/categories")
public class CategoryController {
  private final CategoryService categoryService;
  private final CategoryMapper categoryMapper;

  public CategoryController(CategoryService categoryService, CategoryMapper categoryMapper) {
    this.categoryService = categoryService;
    this.categoryMapper = categoryMapper;
  }

  @GetMapping
  public ResponseEntity<List<CategoryDto>> listCategories() {
    List<CategoryDto> categories = categoryService.listCategory()
        .stream()
        .map(categoryMapper::toDto)
        .toList();
    return ResponseEntity.ok(categories);
  }

  @PostMapping
  public ResponseEntity<CategoryDto> createCategory(
      @Valid @RequestBody CreateCategoryRequest createCategoryRequest) {
    Category category = categoryMapper.toEntity(createCategoryRequest);
    Category categoryToSave = categoryService.createCategory(category);
    return new ResponseEntity<>(
        categoryMapper.toDto(categoryToSave),
        HttpStatus.CREATED);
  }

  @DeleteMapping(path = "/{id}")
  public ResponseEntity<Void> deleteCategory(
      @PathVariable UUID id) {
    categoryService.deleteCatrgory(id);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
  }

}

package com.huybla.blog.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.huybla.blog.domain.dto.CategoryDto;
import com.huybla.blog.mapper.CategoryMapper;
import com.huybla.blog.services.CategoryService;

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
}

package com.huybla.blog.services;

import java.util.List;

import com.huybla.blog.domain.entities.Category;

/**
 * CategoryService
 */
public interface CategoryService {

  List<Category> listCategory();

  Category createCategory(Category category);
}

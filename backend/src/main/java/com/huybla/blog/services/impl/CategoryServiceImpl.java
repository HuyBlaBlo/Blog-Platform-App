package com.huybla.blog.services.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.huybla.blog.domain.entities.Category;
import com.huybla.blog.repositories.CategoryRepository;
import com.huybla.blog.services.CategoryService;

/**
 * CategoryServiceImpl
 */
@Service
public class CategoryServiceImpl implements CategoryService {

  private final CategoryRepository categoryRepository;

  public CategoryServiceImpl(CategoryRepository categoryRepository) {
    this.categoryRepository = categoryRepository;
  }

  @Override
  public List<Category> listCategory() {
    // if here I use findAll method, JPA will get list of Catogory, so it's to be
    // n+1 query problem
    // If i want to count post number of a category I must use another query to
    // count it
    return categoryRepository.findAllWithPotsCount();
  }

  @Override
  @Transactional
  public Category createCategory(Category category) {
    if (categoryRepository.existsByNameIgnoreCase(category.getName())) {
      throw new IllegalArgumentException("Category already exists with this name " + category.getName());
    }

    return categoryRepository.save(category);
  }

  @Override
  public void deleteCatrgory(UUID id) {
    Optional<Category> category = categoryRepository.findById(id);
    if (category.isPresent()) {
      if (!category.get().getPosts().isEmpty()) {
        throw new IllegalStateException("Category has posts assosciated with is");
      }
      categoryRepository.deleteById(id);
    }
  }

}

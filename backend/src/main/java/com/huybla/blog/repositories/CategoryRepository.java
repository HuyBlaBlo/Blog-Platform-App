package com.huybla.blog.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.huybla.blog.domain.entities.Category;

/**
 * CategoryRepository
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category, UUID> {
  @Query("select c from Category c left join fetch c.posts")
  List<Category> findAllWithPotsCount();

  boolean existsByNameIgnoreCase(String name);
}

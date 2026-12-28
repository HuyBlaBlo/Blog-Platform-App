package com.huybla.blog.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.huybla.blog.domain.entities.Post;

/**
 * PostRepository
 */
@Repository
public interface PostRepository extends JpaRepository<Post, UUID> {

}

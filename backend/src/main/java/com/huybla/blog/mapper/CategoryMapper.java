package com.huybla.blog.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import com.huybla.blog.domain.PostStatus;
import com.huybla.blog.domain.dto.CategoryDto;
import com.huybla.blog.domain.dto.CreateCategoryRequest;
import com.huybla.blog.domain.entities.Category;
import com.huybla.blog.domain.entities.Post;

/**
 * CategoryMapper
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CategoryMapper {

  @Mapping(target = "postCount", source = "posts", qualifiedByName = "calculatePostCount")
  CategoryDto toDto(Category category);

  Category toEntity(CreateCategoryRequest createCategoryRequest);

  @Named("calculatePostCount")
  default long calculatePostCount(List<Post> posts) {
    if (null == posts) {
      return 0;
    }

    return posts.stream().filter(post -> PostStatus.PUBLISHED.equals(post.getPostStatus())).count();
  }
}

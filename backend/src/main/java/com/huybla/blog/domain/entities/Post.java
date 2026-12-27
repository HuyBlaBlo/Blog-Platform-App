package com.huybla.blog.domain.entities;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

import com.huybla.blog.domain.PostStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Post
 */
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class Post {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "title", nullable = false)
  private String title;

  @Column(name = "content", nullable = false, columnDefinition = "TEXT")
  private String content;

  @Column(name = "status", nullable = false)
  @Enumerated(EnumType.STRING)
  private PostStatus postStatus;

  @Column(name = "readingTime", nullable = false)
  private Integer readingTime;

  @Column(name = "createdAt", nullable = false)
  private LocalDateTime createAt;

  @Column(name = "updatedAt", nullable = false)
  private LocalDateTime updatedAt;

  @Override
  public int hashCode() {
    return Objects.hash(id, title, content, postStatus, readingTime, createAt, updatedAt);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (!(obj instanceof Post))
      return false;
    Post other = (Post) obj;
    return Objects.equals(id, other.id) && Objects.equals(title, other.title) && Objects.equals(content, other.content)
        && postStatus == other.postStatus && Objects.equals(readingTime, other.readingTime)
        && Objects.equals(createAt, other.createAt) && Objects.equals(updatedAt, other.updatedAt);
  }

  @PrePersist
  protected void onCreate() {
    this.createAt = LocalDateTime.now();
    this.updatedAt = LocalDateTime.now();
  }

  @PreUpdate
  protected void onUpdate() {
    this.updatedAt = LocalDateTime.now();
  }
}

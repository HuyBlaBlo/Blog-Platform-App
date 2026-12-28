package com.huybla.blog.domain.entities;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Tag
 */
@Entity
@Table(name = "tags")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class Tag {

  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "name", nullable = false, unique = true)
  private String name;

  @Override
  public int hashCode() {
    return Objects.hash(id, name);
  }

  @ManyToMany(mappedBy = "tags")
  private Set<Post> posts = new HashSet<>();

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (!(obj instanceof Tag))
      return false;
    Tag other = (Tag) obj;
    return Objects.equals(id, other.id) && Objects.equals(name, other.name);
  }

}

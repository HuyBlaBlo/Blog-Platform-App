package com.huybla.blog.domain.entities;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * User
 */
@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class User {
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;

  @Column(name = "email", nullable = false, unique = true)
  private String email;

  @Column(name = "passWord", nullable = false)
  private String passWord;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "createAt", nullable = false)
  private LocalDateTime createAt;

  @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Post> posts = new ArrayList<>();

  @Override
  public int hashCode() {
    return Objects.hash(id, email, passWord, name, createAt);
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;
    if (!(obj instanceof User))
      return false;
    User other = (User) obj;
    return Objects.equals(id, other.id) && Objects.equals(email, other.email)
        && Objects.equals(passWord, other.passWord) && Objects.equals(name, other.name)
        && Objects.equals(createAt, other.createAt);
  }

  /**
   * Note:
   * I choose protected because if it's private method I can't call callback throw
   * proxy
   * I add PerPersists on the top of this function because before insert to DB,
   * Hibernate will call this func.
   * If don't have this anotation Hibernate wouldn't know onCreate method is
   * exists, so this method never to call,
   * and createAt field will be null, and throw "Column 'createAt' cannot be null"
   */
  protected void onCreate() {
    this.createAt = LocalDateTime.now();
  }
}

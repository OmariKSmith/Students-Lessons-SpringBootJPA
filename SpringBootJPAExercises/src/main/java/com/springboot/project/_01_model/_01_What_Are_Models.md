# 🧩 Spring Data JPA: Models in JPA

- 🔹 A model in Java is the object representation of a      database table 

## 🔹 Defining a Model Class
- <span style="color:#FEE854;">@Entity</span> — Declares the class as a JPA-managed entity.
- <span style="color:#FEE854;">@Table(name = "accounts")</span> — Maps the entity to a specific database table.
- Fields represent columns and should be private with public getters/setters.

## 🔹 Primary Key & Identity
- <span style="color:#FEE854;">@Id</span> — Marks the primary key field.
- <span style="color:#FEE854;">@GeneratedValue(strategy = GenerationType.IDENTITY)</span> — Auto-generates primary key values.
- <span style="color:#FEE854;">@Column(name = "id")</span> — Maps the field to a column with optional constraints.

## 🔹 Field Mapping
- <span style="color:#FEE854;">@Column(name = "username", nullable = false, unique = true)</span> — Maps and constrains the username field.
- <span style="color:#FEE854;">@Column(name = "password", nullable = false)</span> — Maps the password field.

## 🔹 Relationships
- <span style="color:#FEE854;">@OneToMany(mappedBy = "account")</span> — Declares a one-to-many relationship.
- <span style="color:#FEE854;">@ManyToOne</span> — Declares a many-to-one relationship.
- <span style="color:#FEE854;">@JoinColumn(name = "account_id")</span> — Specifies the foreign key column.

## 🔹 Lifecycle & Auditing
- <span style="color:#FEE854;">@CreatedDate</span> — Automatically sets creation timestamp.
- <span style="color:#FEE854;">@LastModifiedDate</span> — Automatically updates modification timestamp.
- <span style="color:#FEE854;">@EnableJpaAuditing</span> — Enables auditing in the configuration class.

## 🔹 Embedded & Transient
- <span style="color:#FEE854;">@Embedded</span> — Embeds a value object inside the entity.
- <span style="color:#FEE854;">@Embeddable</span> — Marks a class as embeddable.
- <span style="color:#FEE854;">@Transient</span> — Excludes a field from persistence.

## 🔹 Sample Model Skeleton

```java
@Entity
@Table(name = "accounts")
public class Account {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true)
  private String username;

  @Column(nullable = false)
  private String password;

  // Getters, setters, constructors...
}

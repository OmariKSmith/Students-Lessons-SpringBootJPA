# 📑 Spring Data JPA: Key Annotations

## 🔹 Entity & Identity
- <span style="color:#FEE854;">@Entity</span> — Marks a class as a JPA entity.
- <span style="color:#FEE854;">@Table(name = "table_name")</span> — Specifies the database table name.
- <span style="color:#FEE854;">@Id</span> — Declares the primary key field.
- <span style="color:#FEE854;">@GeneratedValue(strategy = GenerationType.IDENTITY)</span> — Auto-generates primary key values.
- <span style="color:#FEE854;">@Column(name = "column_name", nullable = false)</span> — Maps a field to a specific column.

## 🔹 Relationships
- <span style="color:#FEE854;">@OneToOne</span> — Defines a one-to-one relationship.
- <span style="color:#FEE854;">@OneToMany</span> — Maps one-to-many relationships.
- <span style="color:#FEE854;">@ManyToOne</span> — Maps many-to-one relationships.
- <span style="color:#FEE854;">@ManyToMany</span> — Defines many-to-many relationships.
- <span style="color:#FEE854;">@JoinColumn(name = "foreign_key")</span> — Specifies the foreign key column.
- <span style="color:#FEE854;">@JoinTable(name = "join_table", joinColumns = ..., inverseJoinColumns = ...)</span> — Used in many-to-many mappings.

## 🔹 Fetching & Cascading
- fetch = <span style="color:#FEE854;">FetchType.LAZY</span> — Loads related entities on demand.
- fetch = <span style="color:#FEE854;">FetchType.EAGER</span> — Loads related entities immediately.
- cascade = <span style="color:#FEE854;">CascadeType</span> — Propagates operations (persist, merge, remove, etc.).

## 🔹 Querying
- <span style="color:#FEE854;">@Query("SELECT e FROM Entity e WHERE e.field = :value")</span> — Defines custom queries, native SQL or JPQL.
- <span style="color:#FEE854;">@Modifying</span> — Marks queries that modify data (e.g., update/delete).
- <span style="color:#FEE854;">@Transactional</span> — Ensures atomic execution of modifying queries.

## 🔹 Auditing
- <span style="color:#FEE854;">@CreatedDate</span> — Captures entity creation timestamp.
- <span style="color:#FEE854;">@LastModifiedDate</span> — Captures last update timestamp.
- <span style="color:#FEE854;">@EnableJpaAuditing</span> — Enables auditing support in configuration.

## 🔹 Miscellaneous
- <span style="color:#FEE854;">@Transient</span> — Excludes a field from persistence.
- <span style="color:#FEE854;">@Embedded</span> — Embeds another class as part of the entity.
- <span style="color:#FEE854;">@Embeddable</span> — Marks a class as embeddable.

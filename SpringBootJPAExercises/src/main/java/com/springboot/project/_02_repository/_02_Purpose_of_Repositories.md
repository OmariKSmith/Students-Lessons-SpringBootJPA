# 🗃️ Spring Data JPA: Repositories

## 🔹 Purpose of the Repository Layer
- Abstracts data access logic.
- Interfaces directly with the database via JPA.
- Enables CRUD operations, custom queries, and pagination.

## 🔹 Key Annotations

- <span style="color:#FEE854;">@Repository</span> — Marks the interface as a Spring-managed data access component.
- <span style="color:#FEE854;">@Query</span> — Declares custom JPQL or native SQL queries.
- <span style="color:#FEE854;">@Modifying</span> — Enables update/delete operations in custom queries.
- <span style="color:#FEE854;">@Transactional</span> — Ensures atomicity for modifying queries.

## 🔹 Interface Structure

```java
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

  Optional<Account> findByUsername(String username);

  @Query("SELECT a FROM Account a WHERE a.status = :status")
  List<Account> findByStatus(@Param("status") String status);

  @Modifying
  @Transactional
  @Query("UPDATE Account a SET a.status = :status WHERE a.id = :id")
  int updateStatusById(@Param("id") Long id, @Param("status") String status);
}


## Repository and Data Access

- @Repository interfaces must extend JpaRepository<Entity, ID> only. No custom implementations without explicit @Repository annotation.
- Custom @Query methods must use named parameters: @Query("SELECT e FROM Entity e WHERE e.id = :id"). Never use positional parameters (?1).
- JPA entities must never be returned directly from @RestController methods. Always map to DTO in the service layer.
- Entity field names must match database column names exactly (case-sensitive). Use @Column(name="...") if they differ.

```java

@Repository
public interface ContractRepository extends JpaRepository<Contract,String> {

    List<Contract> findByCustomerIdAndStatus(String customerId, String status);
}
```

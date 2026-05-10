## JPA Entities

- All JPA entities must have @Entity, @Table(name="..."), and explicit @Id with @GeneratedValue(strategy=GenerationType.IDENTITY).
- Entity class names must be singular: User, not Users. Table names must be plural: users.
- All entity fields must be private with public getters/setters or use Lombok @Getter @Setter.
- Relationships must use @ManyToOne(fetch=FetchType.LAZY), @OneToMany(fetch=FetchType.LAZY), never FetchType.EAGER.
- JPA entities must be in src/main/java/com/company/entity/ directory only.
- Entity constructors must have a no-arg constructor (required by JPA) and an all-args constructor.

```java
@Repository
public interface ContractRepository extends JpaRepository<Contract,String> {

    List<Contract> findByCustomerIdAndStatus(String customerId, String status);
}
```
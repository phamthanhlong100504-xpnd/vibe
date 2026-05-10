<!-- ## Dependency Injection

- All Spring beans must use constructor injection only.
- Using template like this : private final UserRepository userRepository; and using @RequiredArgsConstructor from Lombok is allowed.
- Constructor parameters must be final and in alphabetical order by type name.

## Controller Layer

- @RestController classes must not contain business logic. Only request parsing, delegation, and response mapping.
- Every @RestController method must return a DTO, never a JPA entity.
- @RestController method names must start with HTTP verb: getUser(), postOrder(), deleteItem() — never fetchUser() or retrieveUser().
- All @RequestParam and @PathVariable must have @NotNull, @NotBlank, or @Valid annotations.

## Service Layer

- All public methods in @Service classes must be annotated with @Transactional or @Transactional(readOnly=true).
- @Transactional methods must not call other @Transactional methods in the same class — use a separate service or refactor.
- Business logic must live in @Service classes, never in @RestController or @Repository.
- @Service class names must end with "Service" exactly. No "Manager", "Handler", or "Processor" suffixes.
- Service Layer must have two Layers: Application Service Interface and Domain Service Implementation. Application Service Interface must be in example src/main/java/com/company/service/ directory only, and Domain Service Implementation must be in example src/main/java/com/company/service/impl/ directory only. Application Service Interface must not have any annotations, and Domain Service Implementation must have @Service annotation only.


## Repository and Data Access

- @Repository interfaces must extend JpaRepository<Entity, ID> only. No custom implementations without explicit @Repository annotation.
- Custom @Query methods must use named parameters: @Query("SELECT e FROM Entity e WHERE e.id = :id"). Never use positional parameters (?1).
- JPA entities must never be returned directly from @RestController methods. Always map to DTO in the service layer.
- Entity field names must match database column names exactly (case-sensitive). Use @Column(name="...") if they differ.

## JPA Entities

- All JPA entities must have @Entity, @Table(name="..."), and explicit @Id with @GeneratedValue(strategy=GenerationType.IDENTITY).
- Entity class names must be singular: User, not Users. Table names must be plural: users.
- All entity fields must be private with public getters/setters or use Lombok @Getter @Setter.
- Relationships must use @ManyToOne(fetch=FetchType.LAZY), @OneToMany(fetch=FetchType.LAZY), never FetchType.EAGER.
- JPA entities must be in src/main/java/com/company/entity/ directory only.
- Entity constructors must have a no-arg constructor (required by JPA) and an all-args constructor.

## Optional Handling

- Optional.get() is forbidden. Use Optional.orElseThrow(EntityNotFoundException::new) or Optional.ifPresentOrElse().
- Optional must never be used as a method parameter type. Use @Nullable or throw IllegalArgumentException.
- Optional return types must be checked before use: never chain .get() without .isPresent() check.

## Error Handling

- All @RestController methods must catch checked exceptions and return ResponseEntity with appropriate HTTP status.
- Create a custom exception class extending RuntimeException for each domain: UserNotFoundException, OrderValidationException.
- Custom exceptions must be in src/main/java/com/company/exception/ directory only.
- @ExceptionHandler methods must be in a single @RestControllerAdvice class named GlobalExceptionHandler
- Never catch Exception or Throwable. Catch specific exception types only.
- All caught exceptions must be logged with logger.error("message", exception) before returning error response.

## Validation

- All DTO classes must use Jakarta Bean Validation annotations: @NotNull, @NotBlank, @Email, @Min, @Max, @Pattern.
- @Valid must be used on @RequestBody parameters in @RestController methods.
- Validation error messages must be in English and user-facing: "Email must be valid" not "email.invalid".

## Configuration and Security

- No hardcoded strings, passwords, API keys, or database credentials in code. Use application.properties or application.yml only.
- Sensitive properties must be prefixed with SPRING_ and injected via @Value("${spring.property.name}") or @ConfigurationProperties.
- All @Configuration classes must have @EnableTransactionManagement and @EnableAspectJAutoProxy if using AOP.

## Testing

- Test class names must end with "Test" exactly: UserServiceTest, UserControllerTest. Never "Tests" or "Spec".
- @Service tests must use @ExtendWith(MockitoExtension.class) and mock all @Repository dependencies.
- @RestController tests must use @WebMvcTest(UserController.class) and mock all @Service dependencies.
- Every test method must have exactly one assertion or use assertAll() for multiple assertions.
- Test method names must describe the scenario: testGetUserByIdReturnsUserWhenExists(), testPostOrderThrowsExceptionWhenInvalid().

## File Organization

- src/main/java/com/company/ must contain: controller/, service/, repository/, entity/, dto/, exception/, validation/, config/ directories only.
- src/test/java/com/company/ must mirror src/main/java/com/company/ structure exactly.
- src/main/resources/ must contain: application.properties, application-dev.properties, application-prod.properties only.
- No src/main/java/com/company/util/ directory. Utility methods belong in the service that uses them.

## Naming Conventions

- Class names must use PascalCase: UserService, OrderRepository, CreateUserDto.
- Method names must use camelCase: getUserById(), createNewOrder(), validateEmailFormat().
- Constant names must use UPPER_SNAKE_CASE: MAX_RETRY_ATTEMPTS, DEFAULT_PAGE_SIZE.
- DTO class names must end with "Dto" exactly: CreateUserDto, UpdateOrderDto, UserResponseDto.
- Boolean method names must start with "is" or "has": isActive(), hasPermission(), never getActive().

## Logging
- Use SLF4J Logger with private static final Logger logger = LoggerFactory.getLogger(ClassName.class).
- Log at appropriate levels: logger.debug() for detailed info, logger.info() for general events, logger.warn() for potential issues, logger.error() for exceptions.
- Never log sensitive information such as passwords, credit card numbers, or personally identifiable information (PII).

## Code Formatting
- Use 4 spaces for indentation, no tabs.
- Maximum line length is 120 characters. Break long lines after 80 characters for readability.
- Use blank lines to separate logical sections of code: between methods, between variable declarations and logic, etc.
- Curly braces must be on the same line for methods and control structures: if (condition
) { ... } else { ... }
- Always use @Override annotation when overriding methods from a superclass or interface.

 -->

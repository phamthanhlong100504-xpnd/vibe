## Testing

- Test class names must end with "Test" exactly: UserServiceTest, UserControllerTest. Never "Tests" or "Spec".
- @Service tests must use @ExtendWith(MockitoExtension.class) and mock all @Repository dependencies.
- @RestController tests must use @WebMvcTest(UserController.class) and mock all @Service dependencies.
- Every test method must have exactly one assertion or use assertAll() for multiple assertions.
- Test method names must describe the scenario: testGetUserByIdReturnsUserWhenExists(), testPostOrderThrowsExceptionWhenInvalid().



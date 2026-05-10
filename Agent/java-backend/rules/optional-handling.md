## Optional Handling

- Optional.get() is forbidden. Use Optional.orElseThrow(EntityNotFoundException::new) or Optional.ifPresentOrElse().
- Optional must never be used as a method parameter type. Use @Nullable or throw IllegalArgumentException.
- Optional return types must be checked before use: never chain .get() without .isPresent() check.

```java
public User getUserById(String userId) {
    return userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
}
```

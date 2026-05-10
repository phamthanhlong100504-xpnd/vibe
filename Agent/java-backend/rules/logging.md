## Logging
- Use SLF4J Logger with private static final Logger logger = LoggerFactory.getLogger(ClassName.class).
- Log at appropriate levels: logger.debug() for detailed info, logger.info() for general events, logger.warn() for potential issues, logger.error() for exceptions.
- Never log sensitive information such as passwords, credit card numbers, or personally identifiable information (PII).

```java
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    public User getUserById(Long id) {
        logger.debug("Entering getUserById with id: {}", id);
        try {
            User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
            logger.info("User found with id: {}", id);
            return user;
        } catch (UserNotFoundException e) {
            logger.warn("User not found with id: {}", id);
            throw e;
        } catch (Exception e) {
            logger.error("Error retrieving user with id: {}", id, e);
            throw new RuntimeException("Internal server error");
        }
    }
}
```
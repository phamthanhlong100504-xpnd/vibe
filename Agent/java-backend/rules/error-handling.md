## Error Handling

- All @RestController methods must catch checked exceptions and return ResponseEntity with appropriate HTTP status.
- Create a custom exception class extending RuntimeException for each domain: UserNotFoundException, OrderValidationException.
- Custom exceptions must be in src/main/java/com/company/exception/ directory only.
- @ExceptionHandler methods must be in a single @RestControllerAdvice class named GlobalExceptionHandler
- Never catch Exception or Throwable. Catch specific exception types only.
- All caught exceptions must be logged with logger.error("message", exception) before returning error response.


```java

public class AccessDeniedException extends ResourceException {
    public AccessDeniedException(int code, String message) {
        super(code, message);
    }
    public AccessDeniedException(ExceptionCode exceptionCode) {
        super(exceptionCode.getCode(), Translator.toLocale(exceptionCode.getMessage()));
    }
    public AccessDeniedException(ExceptionCode exceptionCode, Object[] args) {
        super(exceptionCode.getCode(), Translator.toLocale(exceptionCode.getMessage(), args));
    }

    public AccessDeniedException() {
        super(ExceptionCode.ACCESS_DENIED);
    }
}

```

```java
@Getter
public class ESBException extends RuntimeException {
	private final int code;
	private final String message;

	public ESBException() {
		super();
		this.code = 500;
		this.message = "Esb exception";
	}

	public ESBException(String message) {
		super(message);
		this.code = 500;
		this.message = message;
	}

	public ESBException(ExceptionCode code){
		this.code = code.getCode();
		this.message = code.getMessage();
	}
}
```

```java
public enum ExceptionCode {
    AUTH_INVALID_AUTHENTICATION(1002, "authentication.error1002"),
    AUTH_INVALID_TOKEN(401, "authentication.error401"),
    AUTH_TOKEN_EXPIRED(498, "authentication.error498"),
    
    private ExceptionCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
```

```java

@Getter
public class ResourceException extends RuntimeException {

    private int code;
    private String message;

    /**
     * Constructor input code and messages exception
     * @param code
     * @param message
     */
    public ResourceException(int code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    /**
     * Constructor input exception code
     * @param exceptionCode
     */
    public ResourceException(ExceptionCode exceptionCode) {
        super(exceptionCode.getMessage());
        this.code = exceptionCode.getCode();
        this.message = exceptionCode.getMessage();
    }
}
``` 

## Dependency Injection

- All Spring beans must use constructor injection only.
- Using template like this : private final UserRepository userRepository; and using @RequiredArgsConstructor from Lombok is allowed.
- Constructor parameters must be final and in alphabetical order by type name.

```java
@Service
@RequiredArgsConstructor
@Slf4j
public class ContractServiceImpl implements ContractService {
    private final ContractRepository contractRepository;
    private final LoanPaymentScheduleRepository loanPaymentScheduleRepository;
}

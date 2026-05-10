## Service Layer

- All public methods in @Service classes must be annotated with @Transactional or @Transactional(readOnly=true).
- @Transactional methods must not call other @Transactional methods in the same class — use a separate service or refactor.
- Business logic must live in @Service classes, never in @RestController or @Repository.
- @Service class names must end with "Service" exactly. No "Manager", "Handler", or "Processor" suffixes.
- Service Layer must have two Layers: Application Service Interface and Domain Service Implementation. Application Service Interface must be in example src/main/java/com/company/service/ directory only, and Domain Service Implementation must be in example src/main/java/com/company/service/impl/ directory only. Application Service Interface must not have any annotations, and Domain Service Implementation must have @Service annotation only.

```java
public interface ScheduleState {
    @Transactional
    BigDecimal pay(String loanPaymentScheduleId, BigDecimal money,  BigDecimal penaltyFee);
}
```

```java
@Component
@RequiredArgsConstructor
@Slf4j
public class PendingStateImpl implements ScheduleState {

    private final OverdueStateImpl overdueState;
    private final LoanPaymentScheduleRepository scheduleRepository;

    @Override
    @Transactional
    public BigDecimal pay(String loanPaymentScheduleId, BigDecimal amount, BigDecimal penaltyFee) {

        LoanPaymentSchedule entity = scheduleRepository.findById(loanPaymentScheduleId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy kỳ thanh toán với ID: " + loanPaymentScheduleId));
        log.info("[PendingStateImpl] : Xử lý thanh toán cho kỳ ĐẾN HẠN ID: {}, Số tiền nộp: {}", entity.getContractId(), amount);

        BigDecimal remaining = amount;

        // 1. Trừ lãi trước
        BigDecimal interestOwed = entity.getInterestDue().subtract(entity.getInterestPaid());
        if (remaining.compareTo(interestOwed) >= 0) {
            entity.setInterestPaid(entity.getInterestDue());
            remaining = remaining.subtract(interestOwed);
        } else {
            entity.setInterestPaid(entity.getInterestPaid().add(remaining));
            entity.setStatus("PENDING");
            scheduleRepository.save(entity);
            return BigDecimal.ZERO;
        }
        // 2. Trừ gốc
        BigDecimal principalOwed = entity.getPrincipalDue().subtract(entity.getPrinciplePaid());
        if (remaining.compareTo(principalOwed) >= 0) {
            entity.setPrinciplePaid(entity.getPrincipalDue());
            remaining = remaining.subtract(principalOwed);
            entity.setStatus("PAID");
        }else {
            entity.setPrinciplePaid(entity.getPrinciplePaid().add(remaining));
            remaining = BigDecimal.ZERO;
        }
;
        scheduleRepository.save(entity);
        return remaining;
    }
}

```
## Controller Layer

- @RestController classes must not contain business logic. Only request parsing, delegation, and response mapping.
- Every @RestController method must return a DTO, never a JPA entity.
- @RestController method names must start with HTTP verb: getUser(), postOrder(), deleteItem() — never fetchUser() or retrieveUser().
- All @RequestParam and @PathVariable must have @NotNull, @NotBlank, or @Valid annotations.


```java

@PostMapping("/{customerId}/contracts/payment")
    public ApiResponse paymentLoanPaymentSchedule(
            @PathVariable String customerId,
            @RequestBody PaymentRequest request) { // Request chứa scheduleId và amount

        log.info(" [Payment Service] Processing payment - customerId: {}, scheduleId: {}, amount: {}",
                customerId, request.getScheduleId(), request.getAmount());
        
        // Kiểm tra tính hợp lệ cơ bản của số tiền
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            log.warn("️ [Payment Service] Invalid payment amount: {}", request.getAmount());
            return new ErrorResponse("Số tiền thanh toán phải lớn hơn 0");
        }
        try {
            LoanPaymentScheduleResponse response = loanTransactionPaymentService
                    .executePayment(request.getScheduleId(), request.getAmount());

            log.info("[Payment Service] Payment successful - scheduleId: {}, amount: {}",
                    request.getScheduleId(), request.getAmount());
            return new SuccessResponse(response, "Thanh toán kỳ hạn thành công");
        } catch (Exception e) {
            log.error(" [Payment Service] Payment error - scheduleId: {}, amount: {}",
                    request.getScheduleId(), request.getAmount(), e);
            return new ErrorResponse("Lỗi hệ thống: " + e.getMessage());
        }
    }

```
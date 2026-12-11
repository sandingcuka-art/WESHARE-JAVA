package com.weshare.payment;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record CreatePaymentRequest(
        @NotNull Long payerId,
        @NotNull Long recipientId,
        @NotNull @Positive BigDecimal amount
) {
}

package com.weshare.payment;

import com.weshare.user.User;
import com.weshare.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository payments;
    private final UserRepository users;

    public PaymentController(PaymentRepository payments, UserRepository users) {
        this.payments = payments;
        this.users = users;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Payment requestPayment(@Valid @RequestBody CreatePaymentRequest request) {
        if (request.payerId().equals(request.recipientId())) {
            throw new IllegalArgumentException("Payer and recipient must be different users");
        }

        User payer = users.findById(request.payerId())
                .orElseThrow(() -> new EntityNotFoundException("Payer not found"));
        User recipient = users.findById(request.recipientId())
                .orElseThrow(() -> new EntityNotFoundException("Recipient not found"));

        return payments.save(new Payment(payer, recipient, request.amount()));
    }

    @GetMapping
    public List<Payment> findAll() {
        return payments.findAll();
    }

    @PatchMapping("/{id}/settle")
    public Payment settle(@PathVariable Long id) {
        Payment payment = payments.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Payment not found"));
        payment.settle();
        return payments.save(payment);
    }
}

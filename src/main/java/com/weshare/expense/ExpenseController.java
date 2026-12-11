package com.weshare.expense;

import com.weshare.user.User;
import com.weshare.user.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseRepository expenses;
    private final UserRepository users;

    public ExpenseController(ExpenseRepository expenses, UserRepository users) {
        this.expenses = expenses;
        this.users = users;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Expense create(@Valid @RequestBody CreateExpenseRequest request) {
        User paidBy = users.findById(request.paidById())
                .orElseThrow(() -> new EntityNotFoundException("Payer not found"));

        Set<User> participants = new HashSet<>();
        for (Long participantId : request.participantIds()) {
            participants.add(users.findById(participantId)
                    .orElseThrow(() -> new EntityNotFoundException("Participant not found: " + participantId)));
        }

        if (!participants.contains(paidBy)) {
            participants.add(paidBy);
        }

        return expenses.save(new Expense(
                request.description(),
                request.amount(),
                paidBy,
                participants
        ));
    }

    @GetMapping
    public List<Expense> findAll() {
        return expenses.findAll();
    }
}

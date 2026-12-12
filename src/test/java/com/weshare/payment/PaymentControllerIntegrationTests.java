package com.weshare.payment;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.weshare.user.User;
import com.weshare.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PaymentControllerIntegrationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository users;

    @Autowired
    private PaymentRepository payments;

    @Test
    void requestsAndSettlesAPayment() throws Exception {
        User alice = users.save(new User("Alice", "alice-payment@example.com"));
        User bob = users.save(new User("Bob", "bob-payment@example.com"));

        mockMvc.perform(post("/api/payments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "payerId": %d,
                                  "recipientId": %d,
                                  "amount": 60.00
                                }
                                """.formatted(bob.getId(), alice.getId())))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.payer.name").value("Bob"))
                .andExpect(jsonPath("$.recipient.name").value("Alice"))
                .andExpect(jsonPath("$.status").value("REQUESTED"));

        Long paymentId = payments.findAll().get(0).getId();

        mockMvc.perform(patch("/api/payments/{id}/settle", paymentId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SETTLED"));
    }
}

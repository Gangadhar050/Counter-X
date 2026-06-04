package com.CounterX.Controller;
import com.CounterX.dto.PaymentDTO;
import com.CounterX.entity.Payment;
import com.CounterX.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Payment makePayment(
            @RequestBody PaymentDTO paymentDTO) {

        return paymentService
                .processPayment(paymentDTO);
    }
}
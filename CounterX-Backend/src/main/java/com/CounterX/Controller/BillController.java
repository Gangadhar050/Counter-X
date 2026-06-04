package com.CounterX.Controller;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;
import com.CounterX.service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bill")
@CrossOrigin(origins = "*")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping
    public Bill generateBill(
            @Valid @RequestBody BillDTO billDTO) {

        return billService.generateBill(billDTO);
    }
}
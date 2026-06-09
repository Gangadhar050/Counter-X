
package com.CounterX.Controller;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;
import com.CounterX.service.BillService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bills")
@CrossOrigin("*")
public class BillController {

    @Autowired
    private BillService billService;

    // Generate Bill
    @PostMapping
    public Bill generateBill(
            @Valid @RequestBody BillDTO dto) {

        return billService.generateBill(dto);
    }

    // Get Bill By Bill ID
    @GetMapping("/{billId}")
    public Bill getBill(
            @PathVariable Long billId) {

        return billService.getBill(billId);
    }

    // Get Bill By Order ID
    @GetMapping("/order/{orderId}")
    public Bill getBillByOrder(
            @PathVariable Long orderId) {

        return billService.getBillByOrder(orderId);
    }

    // Get Bill By Daily Order Number (Token)
    @GetMapping("/token/{dailyOrderNumber}")
    public List<Bill> getBillsByDailyOrderNumber(
            @PathVariable Integer dailyOrderNumber) {

        return billService.getBillsByDailyOrderNumber(
                dailyOrderNumber);
    }

    // Get All Bills
    @GetMapping
    public List<Bill> getAllBills() {

        return billService.getAllBills();
    }
}

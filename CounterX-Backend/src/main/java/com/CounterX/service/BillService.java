
package com.CounterX.service;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;

import java.util.List;

public interface BillService {

    // Generate Bill
    Bill generateBill(BillDTO dto);

    // Get Bill By Bill ID
    Bill getBill(Long billId);

    // Get Bill By Order ID
    Bill getBillByOrder(Long orderId);

    // Get All Bills
    List<Bill> getAllBills();

    // Get Bill By Daily Order Number (Token)
    List<Bill> getBillsByDailyOrderNumber(
            Integer dailyOrderNumber
    );

}
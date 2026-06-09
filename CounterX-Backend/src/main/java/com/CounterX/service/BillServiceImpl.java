
package com.CounterX.service;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;
import com.CounterX.exception.ResourceNotFoundException;
import com.CounterX.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillServiceImpl
        implements BillService {

    @Autowired
    private BillRepository billRepository;

    @Override
    public Bill generateBill(BillDTO dto) {

        Bill bill = new Bill();

        bill.setOrderId(dto.getOrderId());

        // Daily Order Number (Token)
        bill.setDailyOrderNumber(
                dto.getDailyOrderNumber());

        // DINE_IN / TAKE_AWAY
        bill.setOrderType(
                dto.getOrderType());

        bill.setTotalAmount(
                dto.getTotalAmount());

        bill.setBillDateTime(
                LocalDateTime.now());

        return billRepository.save(bill);
    }

    @Override
    public Bill getBill(Long billId) {

        return billRepository.findById(billId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill Not Found"));
    }

    @Override
    public Bill getBillByOrder(Long orderId) {

        return billRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Bill Not Found For Order Id : "
                                        + orderId));
    }

    @Override
    public List<Bill> getAllBills() {

        return billRepository.findAll();
    }

    @Override
    public List<Bill> getBillsByDailyOrderNumber(
            Integer dailyOrderNumber) {

        return billRepository.findByDailyOrderNumber(
                dailyOrderNumber);
    }
}


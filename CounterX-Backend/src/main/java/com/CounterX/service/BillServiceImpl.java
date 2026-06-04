package com.CounterX.service;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;
import com.CounterX.repository.BillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
@Service
public class BillServiceImpl implements BillService {

    @Autowired
    private BillRepository billRepository;
    @Override
    public Bill generateBill(BillDTO billDTO) {

        if (billDTO.getQuantity() == null) {
            throw new RuntimeException("Quantity is required");
        }

        if (billDTO.getPrice() == null) {
            throw new RuntimeException("Price is required");
        }

        Bill bill = new Bill();

        bill.setFoodName(billDTO.getFoodName());
        bill.setQuantity(billDTO.getQuantity());
        bill.setPrice(billDTO.getPrice());

        double total =
                billDTO.getQuantity() *
                        billDTO.getPrice();

        bill.setTotalAmount(total);

        return billRepository.save(bill);
    }
}

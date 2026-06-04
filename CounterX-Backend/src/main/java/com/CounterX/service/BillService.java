package com.CounterX.service;

import com.CounterX.dto.BillDTO;
import com.CounterX.entity.Bill;

public interface BillService {

    Bill generateBill(BillDTO billDTO);
}
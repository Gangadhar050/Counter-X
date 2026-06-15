
package com.CounterX.repository;

import com.CounterX.entity.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BillRepository
        extends JpaRepository<Bill, Long> {

    // Get Bill By Order ID
    Optional<Bill> findByOrderId(Long orderId);

    // Get Bill By Daily Order Number (Token)
    List<Bill> findByDailyOrderNumber(
            Integer dailyOrderNumber);

    // Get Bills Between Dates
    List<Bill> findByBillDateTimeBetween(
            LocalDateTime startDate,
            LocalDateTime endDate);
}

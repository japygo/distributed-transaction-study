package com.example.point.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.point.domain.PointTransactionHistory;

public interface PointTransactionHistoryRepository extends JpaRepository<PointTransactionHistory, Long> {
    PointTransactionHistory findByRequestIdAndTransactionType(
        String requestId,
        PointTransactionHistory.TransactionType transactionType
    );
}

package com.example.product.infrastructure;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.product.domain.ProductTransactionHistory;

public interface ProductTransactionHistoryRepository extends JpaRepository<ProductTransactionHistory, Long> {
    List<ProductTransactionHistory> findAllByRequestIdAndTransactionType(
        String requestId,
        ProductTransactionHistory.TransactionType transactionType
    );
}

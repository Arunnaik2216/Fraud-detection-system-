package com.arun.fraud.repository;

import com.arun.fraud.entity.Transaction;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

  Page<Transaction> findAllByOrderByCreatedAtDesc(Pageable pageable);

  Page<Transaction> findByDecisionOrderByCreatedAtDesc(String decision, Pageable pageable);

  List<Transaction> findByUserEmailOrderByCreatedAtDesc(String userEmail);

  long countByDecision(String decision);
}

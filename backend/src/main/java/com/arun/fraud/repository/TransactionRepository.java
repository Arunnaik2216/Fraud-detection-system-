package com.arun.fraud.repository;
import com.arun.fraud.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
public interface TransactionRepository extends JpaRepository<Transaction,Long>{
  // Pageable adds LIMIT/OFFSET, so we fetch one page, not the table.
  Page<Transaction> findAllByOrderByCreatedAtDesc(Pageable pageable);
  List<Transaction> findByUserEmailOrderByCreatedAtDesc(String userEmail);
  long countByDecision(String decision);
}

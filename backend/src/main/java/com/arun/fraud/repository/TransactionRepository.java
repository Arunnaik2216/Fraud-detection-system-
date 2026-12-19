package com.arun.fraud.repository;
import com.arun.fraud.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TransactionRepository extends JpaRepository<Transaction,Long>{
  List<Transaction> findTop50ByOrderByCreatedAtDesc();
  List<Transaction> findByUserEmailOrderByCreatedAtDesc(String userEmail);
  long countByDecision(String decision);
}

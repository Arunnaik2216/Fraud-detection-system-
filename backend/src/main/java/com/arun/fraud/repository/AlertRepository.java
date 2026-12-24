package com.arun.fraud.repository;
import com.arun.fraud.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface AlertRepository extends JpaRepository<Alert,Long>{
  Page<Alert> findByStatusOrderByCreatedAtDesc(String status, Pageable pageable);
  long countByStatus(String status);
}

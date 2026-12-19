package com.arun.fraud.repository;
import com.arun.fraud.entity.Alert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface AlertRepository extends JpaRepository<Alert,Long>{
  List<Alert> findByStatusOrderByCreatedAtDesc(String status);
}

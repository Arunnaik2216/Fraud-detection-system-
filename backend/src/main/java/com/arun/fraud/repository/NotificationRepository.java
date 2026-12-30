package com.arun.fraud.repository;
import com.arun.fraud.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
public interface NotificationRepository extends JpaRepository<Notification,Long>{

  List<Notification> findTop20ByUserEmailOrderByCreatedAtDesc(String userEmail);

  Optional<Notification> findByIdAndUserEmail(Long id,String userEmail);
}

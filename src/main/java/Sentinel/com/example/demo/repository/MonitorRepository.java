package Sentinel.com.example.demo.repository;

import Sentinel.com.example.demo.entity.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonitorRepository extends JpaRepository<Monitor, Long> {
    List<Monitor> findByOwnerId(Long userId);
}

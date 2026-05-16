package Sentinel.com.example.demo.repository;

import Sentinel.com.example.demo.entity.MonitorStats;
import org.springframework.data.jpa.repository.JpaRepository;


import java.time.LocalDate;
import java.util.Optional;

public interface MonitorStatsRepository extends JpaRepository<MonitorStats, Long> {
    Optional<MonitorStats> findByMonitorIdAndDate(Long monitorId, LocalDate date);
}

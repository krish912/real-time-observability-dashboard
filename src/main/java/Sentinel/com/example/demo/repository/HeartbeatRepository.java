package Sentinel.com.example.demo.repository;

import Sentinel.com.example.demo.entity.HeartBeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HeartbeatRepository extends JpaRepository<HeartBeat, Long> {
    List<HeartBeat> findTop100ByMonitorIdOrderByTimestampDesc(Integer monitorId);

    void deleteByTimestampBefore(LocalDateTime localDateTime);

    List<HeartBeat> findByMonitorIdAndTimestampBetween(Long id, LocalDateTime startOfYesterday, LocalDateTime endOfYesterday);
}

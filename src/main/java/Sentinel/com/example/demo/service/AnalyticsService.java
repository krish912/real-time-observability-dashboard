package Sentinel.com.example.demo.service;

import Sentinel.com.example.demo.entity.HeartBeat;
import Sentinel.com.example.demo.entity.Monitor;
import Sentinel.com.example.demo.entity.MonitorStats;
import Sentinel.com.example.demo.repository.HeartbeatRepository;
import Sentinel.com.example.demo.repository.MonitorRepository;
import Sentinel.com.example.demo.repository.MonitorStatsRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private HeartbeatRepository heartbeatRepository;
    @Autowired
    private MonitorStatsRepository monitorStatsRepository;
    @Autowired
    private MonitorRepository monitorRepository;

    @Scheduled(cron = " 0 0 1 * * * ")
    @Transactional
    public void generateDailyStats() {
        LocalDate yesterday=LocalDate.now().minusDays(1);
        LocalDateTime startOfYesterday=yesterday.atStartOfDay();
        LocalDateTime endOfYesterday=startOfYesterday.plusDays(1);

        List<Monitor> allMonitors=monitorRepository.findAll();
        for (Monitor monitor:allMonitors) {
            // 1. Fetch all heartbeats for this monitor from yesterday
            List<HeartBeat>heartBeats=heartbeatRepository.findByMonitorIdAndTimestampBetween(monitor.getId(), startOfYesterday, endOfYesterday);

            if(heartBeats.isEmpty()) continue;
            // 2. Calculate Uptime Percentage
            long totalPings=heartBeats.size();
            long upPings=heartBeats.stream().filter(HeartBeat::isStatus).count();
            double upTimePercentage=upPings/totalPings;
            // 3. Calculate Average Response Time
            double avgResponseTime=heartBeats.stream()
                    .mapToLong(HeartBeat::getResponseTimeMillis)
                    .average()
                    .orElse(0.0);

            // 4. Save to MonitorStats
            MonitorStats stats=new MonitorStats();
            stats.setMonitorId(monitor.getId());
            stats.setDate(yesterday);
            stats.setUpTimePercentage(upTimePercentage);
            stats.setAverageResponseTime((long)avgResponseTime);

            monitorStatsRepository.save(stats);
        }
        // 5. PURGE: Delete raw data older than 2 days to keep DB light
        // (We keep 2 days just in case we need to re-run the stats)
        heartbeatRepository.deleteByTimestampBefore(LocalDateTime.now().minusDays(2));
        System.out.println("Analytics Pro-Move: Daily stats generated for " + yesterday);
    }

}

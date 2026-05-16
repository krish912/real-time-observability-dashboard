package Sentinel.com.example.demo.service;

import Sentinel.com.example.demo.entity.HeartBeat;
import Sentinel.com.example.demo.entity.Monitor;
import Sentinel.com.example.demo.repository.HeartbeatRepository;
import Sentinel.com.example.demo.repository.MonitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MonitoringService {
    @Autowired
    MonitorRepository monitorRepository;

    @Autowired
    HeartbeatRepository heartbeatRepository;

    @Scheduled(fixedRate = 60000)
    public void checkWebsite(){
        List<Monitor> monitors=monitorRepository.findAll();

        for(Monitor monitor:monitors){
            // 1. Start a timer to measure response time
            long startTime = System.currentTimeMillis();
            boolean currentStatus= isWebsiteUp(monitor.getUrl());
            long endTime = System.currentTimeMillis();
            long responseTime = endTime - startTime;

            // 2. Update the main Monitor status (Current State)
            monitor.setUp(currentStatus);
            monitor.setLastChecked(LocalDateTime.now());
            monitorRepository.save(monitor);

            // 3. NEW: Save a Heartbeat (Historical Record)
            HeartBeat heartbeat = new HeartBeat();
            heartbeat.setMonitor(monitor);
            heartbeat.setStatus(currentStatus);
            heartbeat.setTimestamp(LocalDateTime.now());
            heartbeat.setResponseTimeMillis(responseTime);
            heartbeatRepository.save(heartbeat);

            System.out.println("Checked: " + monitor.getUrl() +
                    " | Status: " + (currentStatus ? "UP" : "DOWN") +
                    " | Speed: " + responseTime + "ms");
        }
    }
    private boolean isWebsiteUp(String urlString){
        try{
            URL url =new URL(urlString);
            HttpURLConnection connection= (HttpURLConnection)  url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.connect();

            int responseCode = connection.getResponseCode();
            return (responseCode>=200 && responseCode<=400);

        }
        catch(Exception ex){
            return false;
        }
    }
}

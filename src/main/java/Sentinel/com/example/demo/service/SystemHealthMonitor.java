package Sentinel.com.example.demo.service;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class SystemHealthMonitor {
    private final MeterRegistry meterRegistry;
    public SystemHealthMonitor(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    public Map<String, Object> checkSystemReliability() {
        Map<String, Object> report = new HashMap<>();
        // 1. Fetch JVM Memory Usage
        double memoryUsed= meterRegistry.get("jvm.memory.used").gauge().value();
        double memoryMax= meterRegistry.get("jvm.memory.max").gauge().value();
        double usageRatio= (memoryUsed/memoryMax)*100;

        String status;
        String actionTaken = "None";


        // 2. Threshold Logic (The "SRE" Part)
        if (usageRatio > 85.0) {
            status = "CRITICAL";
            actionTaken = triggerEmergencyCacheClear(); // The "Healing" act
        } else {
            status = "HEALTHY";
        }


        report.put("component", "Edge-node-simulator");
        report.put("memoryUsage", String.format("%.2f%%", usageRatio));
        report.put("status", status);
        report.put("recoveryAction", actionTaken);
        report.put("timeStamp", LocalDateTime.now());

        return report;
    }

    private String triggerEmergencyCacheClear() {
        System.out.println("SRE Alert: High Saturation. Executing Emergency Cache Clear...");
        return "Cache Purged / Connection Pool Reset";
    }
}

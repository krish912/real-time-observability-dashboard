package Sentinel.com.example.demo.controller;

import Sentinel.com.example.demo.service.SystemHealthMonitor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/observability")
@CrossOrigin(origins = "*")
public class ObservabilityController {

    @Autowired
    private SystemHealthMonitor systemHealthMonitor;

    @GetMapping("/health-check")
    public ResponseEntity<Map<String, Object>> getLiveTelemetry() {
        System.out.println("SRE Alert: Getting Live Telemetry...");
        return ResponseEntity.ok(systemHealthMonitor.checkSystemReliability());
    }
}

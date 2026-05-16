package Sentinel.com.example.demo.controller;

import Sentinel.com.example.demo.dto.MonitorDTO;
import Sentinel.com.example.demo.entity.Monitor;
import Sentinel.com.example.demo.entity.User;
import Sentinel.com.example.demo.repository.MonitorRepository;
import Sentinel.com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monitors")
public class MonitorController {
    @Autowired
    private MonitorRepository monitorRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> addMonitor(@RequestBody MonitorDTO request) {
        User user= userRepository.findById(request.getUserId()).orElseThrow( () -> new RuntimeException("User not found with ID: " + request.getUserId()));

        Monitor monitor = new Monitor();
        monitor.setUrl(request.getUrl());
        monitor.setFriendlyName(request.getFriendlyName());
        monitor.setOwner(user);
        monitor.setUp(true);

        monitorRepository.save(monitor);

        return ResponseEntity.ok("Website " + request.getUrl() + " is now being monitored!");
    }
    @GetMapping("/user/{userId}")
    public List<Monitor> getMyMonitors(@PathVariable Long userId) {
        return monitorRepository.findByOwnerId(userId);
    }

}

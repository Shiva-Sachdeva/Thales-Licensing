
package com.thaleslicensing.Thales.Licensing.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public Map<String, Object> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        response.put("message", "Thales Licensing Service is running");
        response.put("version", "0.0.1-SNAPSHOT");
        response.put("java_version", System.getProperty("java.version"));
        response.put("os_name", System.getProperty("os.name"));
        response.put("os_version", System.getProperty("os.version"));
        response.put("os_arch", System.getProperty("os.arch"));
        return response;
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }

    @GetMapping("/info")
    public Map<String, Object> info() {
        Map<String, Object> response = new HashMap<>();
        response.put("application", "Thales Licensing Service");
        response.put("description", "Thales Licensing Functionality for Linux");
        response.put("version", "0.0.1-SNAPSHOT");
        response.put("build_time", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        // Runtime information
        Runtime runtime = Runtime.getRuntime();
        Map<String, Object> runtimeInfo = new HashMap<>();
        runtimeInfo.put("max_memory_mb", runtime.maxMemory() / 1024 / 1024);
        runtimeInfo.put("total_memory_mb", runtime.totalMemory() / 1024 / 1024);
        runtimeInfo.put("free_memory_mb", runtime.freeMemory() / 1024 / 1024);
        runtimeInfo.put("used_memory_mb", (runtime.totalMemory() - runtime.freeMemory()) / 1024 / 1024);
        runtimeInfo.put("available_processors", runtime.availableProcessors());
        
        response.put("runtime", runtimeInfo);
        
        return response;
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        Map<String, Object> response = new HashMap<>();
        
        // Basic status
        response.put("service_status", "RUNNING");
        response.put("uptime_ms", System.currentTimeMillis());
        response.put("timestamp", LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        
        // Environment info
        Map<String, Object> environment = new HashMap<>();
        environment.put("os", System.getProperty("os.name"));
        environment.put("java_home", System.getProperty("java.home"));
        environment.put("user_dir", System.getProperty("user.dir"));
        environment.put("user_name", System.getProperty("user.name"));
        environment.put("is_linux", System.getProperty("os.name").toLowerCase().contains("linux"));
        
        response.put("environment", environment);
        
        return response;
    }
}

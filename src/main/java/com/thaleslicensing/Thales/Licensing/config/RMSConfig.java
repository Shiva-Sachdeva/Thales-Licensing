package com.thaleslicensing.Thales.Licensing.config;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Slf4j
@Configuration
public class RMSConfig {


    @PostConstruct
    public void loadNativeLibraries() {
        try {
            // 1️⃣ The correct runtime path inside Docker container
            String libPath = "/opt/thales/native/linux-x86-64/libls64.so";
            System.load(libPath);
            System.out.println("✅ Thales native library loaded successfully from: " + libPath);
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Failed to load Thales native library: " + e.getMessage());
        }
    }
}


package com.thaleslicensing.Thales.Licensing.controller;

import com.thaleslicensing.Thales.Licensing.service.ThalesLicenseService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/thales")
@RequiredArgsConstructor
@Slf4j
public class ThalesLicenseController {

    private final ThalesLicenseService thalesLicenseService;

    /**
     * GET /license/uuid
     * Generates and returns the Thales locking code (UUID)
     */
    @GetMapping("/uuid")
    public ResponseEntity<String> generateUuid() {
        String result = thalesLicenseService.generateUuidLockingCode();
        return ResponseEntity.ok(result);
    }

    /**
     * POST /license/apply?v2cFilePath=/path/to/license.v2c
     * Applies the provided .v2c license file.
     */
    @PostMapping("/apply")
    public ResponseEntity<String> applyLicense(@RequestParam String v2cFilePath) {
        String result = thalesLicenseService.applyLicense(v2cFilePath);
        return ResponseEntity.ok(result);
    }

    /**
     * GET /license/verify
     * Verifies the installed license and returns feature details.
     */
    @GetMapping("/verify")
    public ResponseEntity<String> verifyLicense() {
        String result = thalesLicenseService.verifyLicense();
        return ResponseEntity.ok(result);
    }
  /*  @GetMapping("/uuid/generate")
    public ResponseEntity<Map<String, Object>> generateUuid() {
        log.info("Request received to generate machine UUID");
        try {
            String uuid = thalesLicenseService.generateMachineUuid();
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("uuid", uuid);
            response.put("message", "Machine UUID generated successfully");
            response.put("timestamp", System.currentTimeMillis());
            
            log.info("Successfully generated UUID: {}", uuid);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error generating UUID", e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    @GetMapping("/machine-info")
    public ResponseEntity<Map<String, Object>> getMachineInfo() {
        log.info("Request received to get machine information");
        try {
            ThalesLicenseService.MachineInfo machineInfo = thalesLicenseService.getMachineInfo();
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("machineInfo", machineInfo);
            response.put("message", "Machine information retrieved successfully");
            response.put("timestamp", System.currentTimeMillis());
            
            log.info("Successfully retrieved machine info for UUID: {}", machineInfo.getUuid());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting machine info", e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    @PostMapping("/uuid/validate")
    public ResponseEntity<Map<String, Object>> validateUuid(@RequestBody Map<String, String> request) {
        String uuid = request.get("uuid");
        log.info("Request received to validate UUID: {}", uuid);
        
        try {
            boolean isValid = thalesLicenseService.validateUuid(uuid);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("uuid", uuid);
            response.put("valid", isValid);
            response.put("message", isValid ? "UUID is valid" : "UUID is invalid");
            response.put("timestamp", System.currentTimeMillis());
            
            log.info("UUID validation result for {}: {}", uuid, isValid);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error validating UUID: {}", uuid, e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("uuid", uuid);
            errorResponse.put("error", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getLicenseStatus() {
        log.info("Request received to get license status");
        try {
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("service", "Thales License Service");
            response.put("status", "Active");
            response.put("message", "Thales License Service is running");
            response.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error getting license status", e);
            
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("error", e.getMessage());
            errorResponse.put("timestamp", System.currentTimeMillis());
            
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }*/
}


package com.thaleslicensing.Thales.Licensing.service;

import com.sntl.licensing.LicensingAPI;
import com.sntl.licensing.LicensingException;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.PointerByReference;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ThalesLicenseService {

    public String generateUuidLockingCode() {
        PointerByReference identityRef = new PointerByReference();
        PointerByReference serializedRef = new PointerByReference();

        try {
            log.info("Initializing Thales Licensing API...");

            // Load and initialize native library
            LicensingAPI api = new LicensingAPI();
            var nativeLib = LicensingAPI.getInstance();

            // Create Identity object
            int status = nativeLib.sntl_licensing_identity_new(null, null, identityRef);
            if (status != 0) {
                throw new LicensingException(status, "sntl_licensing_identity_new failed, code: " + status);
            }

            // Serialize identity (locking code)
            status = nativeLib.sntl_licensing_identity_serialize(identityRef.getValue(), serializedRef);
            if (status != 0) {
                throw new LicensingException(status, "sntl_licensing_identity_serialize failed, code: " + status);
            }

            // Extract string from returned pointer
            Pointer serializedPointer = serializedRef.getValue();
            String lockingCode = serializedPointer.getString(0, "UTF-8").trim();

            log.info("Generated Locking Code (UUID): {}", lockingCode);

            // Free allocated memory
            nativeLib.sntl_licensing_free(serializedPointer);
            nativeLib.sntl_licensing_identity_delete(identityRef.getValue());
            LicensingAPI.cleanup();

            return lockingCode;

        } catch (LicensingException e) {
            log.error("Licensing error while generating locking code", e);
            return "Error: " + e.getMessage();
        } catch (Exception e) {
            log.error("Unexpected error while generating locking code", e);
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Step 2: Apply the .v2c license file
     */
    public String applyLicense(String v2cFilePath) {
        PointerByReference installOutputRef = new PointerByReference();

        try {
            log.info("Applying license from file: {}", v2cFilePath);
            LicensingAPI api = new LicensingAPI();
            var nativeLib = LicensingAPI.getInstance();

            int status = nativeLib.sntl_licensing_install(
                    null,           // app context
                    v2cFilePath,    // path to license file (.v2c)
                    null,           // attributes
                    installOutputRef
            );

            if (status != 0) {
                throw new LicensingException(status, "sntl_licensing_install failed, code: " + status);
            }

            Pointer output = installOutputRef.getValue();
            String result = output.getString(0, "UTF-8").trim();
            log.info("✅ License installed successfully: {}", result);

            nativeLib.sntl_licensing_free(output);
            LicensingAPI.cleanup();

            return "License installation successful: " + result;

        } catch (LicensingException e) {
            log.error("Licensing error during installation", e);
            return "Error: " + e.getMessage();
        } catch (Exception e) {
            log.error("Unexpected error during license installation", e);
            return "Error: " + e.getMessage();
        }
    }

    /**
     * Step 3: Verify installed license / get license info
     */
    public String verifyLicense() {
        PointerByReference infoRef = new PointerByReference();

        try {
            log.info("Verifying installed Thales license...");
            LicensingAPI api = new LicensingAPI();
            var nativeLib = LicensingAPI.getInstance();

            // Retrieve installed license info
            int status = nativeLib.sntl_licensing_get_info(
                    null,
                    "vendor_info",  // optional vendor scope
                    "feature_info", // optional key or XML tag
                    infoRef
            );

            if (status != 0) {
                throw new LicensingException(status, "sntl_licensing_get_info failed, code: " + status);
            }

            Pointer infoPtr = infoRef.getValue();
            String infoXml = infoPtr.getString(0, "UTF-8").trim();

            log.info("✅ Installed License Info:\n{}", infoXml);

            nativeLib.sntl_licensing_free(infoPtr);
            LicensingAPI.cleanup();

            return infoXml;

        } catch (LicensingException e) {
            log.error("Licensing error during verification", e);
            return "Error: " + e.getMessage();
        } catch (Exception e) {
            log.error("Unexpected error during license verification", e);
            return "Error: " + e.getMessage();
        }
    }
}

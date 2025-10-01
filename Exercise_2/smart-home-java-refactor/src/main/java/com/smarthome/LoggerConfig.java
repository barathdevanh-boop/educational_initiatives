package com.smarthome;
import java.io.InputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;
public final class LoggerConfig {
    private static final Logger LOGGER = Logger.getLogger(LoggerConfig.class.getName());
    private LoggerConfig() {}
    public static void init() {
        try (InputStream is = LoggerConfig.class.getClassLoader().getResourceAsStream("logging.properties")) {
            if (is != null) {
                LogManager.getLogManager().readConfiguration(is);
            } else {
                LOGGER.warning("logging.properties not found; using default logging configuration.");
            }
        } catch (Exception ex) {
            System.err.println("Failed to configure logging: " + ex.getMessage());
        }
    }
}

package com.smarthome;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Logger;
public final class Config {
    private static final Logger LOGGER = Logger.getLogger(Config.class.getName());
    private static final Properties PROPS = new Properties();
    static {
        try (InputStream is = Config.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) PROPS.load(is);
            else LOGGER.warning("config.properties not found; using defaults.");
        } catch (IOException e) {
            LOGGER.warning("Failed to load config.properties: " + e.getMessage());
        }
    }
    private Config() {}
    public static String get(String key, String def) { return PROPS.getProperty(key, def); }
    public static int getInt(String key, int def) {
        String v = PROPS.getProperty(key);
        if (v == null) return def;
        try { return Integer.parseInt(v.trim()); } catch (NumberFormatException ex) {
            LOGGER.warning("Invalid integer for key " + key + ", using default " + def);
            return def;
        }
    }
}

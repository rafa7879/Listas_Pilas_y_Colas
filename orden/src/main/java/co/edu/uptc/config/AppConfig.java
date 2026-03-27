package co.edu.uptc.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.logging.log4j.Logger;

public class AppConfig {

    private static final String CONFIG_FILE = "config/dev_config.properties";
    private static final Properties props   = new Properties();
    private static final Logger logger = AppLogger.get(AppConfig.class);

    static { loadProperties(); }

    private AppConfig() {}

    private static void loadProperties() {
        try (InputStream is = AppConfig.class
                .getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {
            if (is != null) {
                props.load(is);
            } else {
                logger.error("Archivo de configuración no encontrado: {}", CONFIG_FILE);
            }
        } catch (IOException e) {
            logger.error("Error al cargar el archivo de configuración: {}", CONFIG_FILE, e);
        }
    }

    public static int getInt(String key, int defaultValue) {
        try {
            return Integer.parseInt(props.getProperty(key));
        } catch (NumberFormatException | NullPointerException e) {
            return defaultValue;
        }
    }

    public static double getDouble(String key, double defaultValue) {
        try {
            return Double.parseDouble(props.getProperty(key));
        } catch (NumberFormatException | NullPointerException e) {
            return defaultValue;
        }
    }
    public static String getString(String key, String defaultValue) {
        String value = props.getProperty(key);
        return (value != null && !value.trim().isEmpty()) ? value.trim() : defaultValue;
    }
}
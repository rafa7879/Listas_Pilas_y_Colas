package co.edu.uptc.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AppLogger {

    private AppLogger() {}

    public static Logger get(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }
}
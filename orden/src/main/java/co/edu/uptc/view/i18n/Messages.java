package co.edu.uptc.view.i18n;

import co.edu.uptc.config.AppConfig;
import co.edu.uptc.config.AppLogger;

import java.util.Locale;
import java.util.ResourceBundle;
import org.apache.logging.log4j.Logger;

public class Messages {

    private static ResourceBundle bundle = load(resolveLanguage());
    private static final Logger logger = AppLogger.get(Messages.class);

    private Messages() {}

    public static void setLanguage(Language language) {
        bundle = load(language);
    }

    public static String get(String key) {
        return bundle.getString(key);
    }

    private static Language resolveLanguage() {
        String lang = AppConfig.getString("app.language", "SPANISH");
        try {
            return Language.valueOf(lang.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Language.SPANISH;
        }
    }

    private static ResourceBundle load(Language language) {
        String suffix = switch (language) {
            case SPANISH    -> "es";
            case ENGLISH    -> "en";
            case PORTUGUESE -> "pt";
        };
        try {
            return ResourceBundle.getBundle("messages_" + suffix, Locale.ROOT);
        } catch (Exception e) {
            logger.error("No se pudo cargar el bundle de mensajes para idioma: {}", language, e);
            return ResourceBundle.getBundle("messages_es", Locale.ROOT);
        }
    }
}
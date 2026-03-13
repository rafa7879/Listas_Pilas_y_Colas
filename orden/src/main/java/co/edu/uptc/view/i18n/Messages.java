package co.edu.uptc.view.i18n;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Acceso a los textos de la app.
 *
 * Los textos están en:
 *   resources/messages_es.properties
 *   resources/messages_en.properties
 *   resources/messages_fr.properties
 *
 * Uso:
 *   Messages.get("person.added")
 *   Messages.setLanguage(Language.ENGLISH)
 */
public class Messages {

    private static ResourceBundle bundle = load(Language.SPANISH);

    private Messages() {}

    public static void setLanguage(Language language) {
        bundle = load(language);
    }

    public static String get(String key) {
        return bundle.getString(key);
    }

    private static ResourceBundle load(Language language) {
        String suffix = switch (language) {
            case SPANISH -> "es";
            case ENGLISH -> "en";
            case FRENCH  -> "fr";
        };

        // DEBUG - borra esto después
        System.out.println("Classpath: " + System.getProperty("java.class.path"));

        return ResourceBundle.getBundle("messages_" + suffix, Locale.ROOT);
    }
}
package co.edu.uptc.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateFormatter {

    public static final DateTimeFormatter DATE_FMT     = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter DATETIME_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private DateFormatter() {}

    public static LocalDate parseDate(String raw) {
        try {
            return LocalDate.parse(raw.trim(), DATE_FMT);
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }

    public static LocalDateTime parseDateTime(String raw) {
        try {
            return LocalDateTime.parse(raw.trim(), DATETIME_FMT);
        } catch (DateTimeParseException | NullPointerException e) {
            return null;
        }
    }
}
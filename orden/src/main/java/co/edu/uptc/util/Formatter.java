package co.edu.uptc.util;

import co.edu.uptc.pojo.Accounting;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;

import java.time.LocalDate;
import java.time.Period;

public class Formatter {

    private Formatter() {}

    public static String formatPerson(Person p) {
        int age = Period.between(p.getBirthdate(), LocalDate.now()).getYears();
        return String.format("%-30s %-30s %-8s %d",
            p.getName(), p.getLastName(), String.valueOf(p.getGender()), age);
    }

    public static String formatMovement(Accounting a) {
        String type = a.isMovementType() ? "(+) INGRESO" : "(-) EGRESO";
        return String.format("[%s] %-35s $%12.2f | %s",
            type, a.getDescription(), a.getMovementValue(),
            a.getDate().format(DateFormatter.DATETIME_FMT));
    }

    public static String formatProduct(Product p) {
        return String.format("[ID: %6.0f] %-35s $%12.2f  %s",
            p.getId(), p.getDescription(),
            p.getPrice(), p.getMeasurementUnit().name());
    }
}
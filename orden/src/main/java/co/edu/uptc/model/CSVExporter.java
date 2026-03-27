package co.edu.uptc.model;

import co.edu.uptc.pojo.Accounting;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;
import co.edu.uptc.util.DateFormatter;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class CSVExporter {

    private CSVExporter() {}

    public static void exportPersons(List<Person> persons, String fileName) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ensureCsv(fileName)))) {
            pw.println("id,name,lastName,gender,birthdate");
            for (Person p : persons)
                pw.printf("%s,%s,%s,%s,%s%n",
                    p.getId(), p.getName(), p.getLastName(),
                    p.getGender(), p.getBirthdate());
        }
    }

    public static void exportMovements(List<Accounting> movements, String fileName) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ensureCsv(fileName)))) {
            pw.println("description,type,value,date");
            for (Accounting a : movements)
                pw.printf("%s,%s,%.2f,%s%n",
                    a.getDescription(),
                    a.isMovementType() ? "INCOME" : "EXPENSE",
                    a.getMovementValue(),
                    a.getDate().format(DateFormatter.DATETIME_FMT));
        }
    }

    public static void exportProducts(List<Product> products, String fileName) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(ensureCsv(fileName)))) {
            pw.println("id,description,price,measurementUnit");
            for (Product p : products)
                pw.printf("%s,%s,%.2f,%s%n",
                    p.getId(), p.getDescription(),
                    p.getPrice(), p.getMeasurementUnit().name());
        }
    }

    private static String ensureCsv(String fileName) {
        return fileName.endsWith(".csv") ? fileName : fileName + ".csv";
    }
}
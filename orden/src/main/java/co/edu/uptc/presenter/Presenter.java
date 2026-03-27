package co.edu.uptc.presenter;

import co.edu.uptc.config.AppConfig;
import co.edu.uptc.config.AppLogger;
import co.edu.uptc.interfaces.ModelInterface;
import co.edu.uptc.interfaces.PresenterInterface;
import co.edu.uptc.model.CSVExporter;
import co.edu.uptc.model.ModelImplement;
import co.edu.uptc.pojo.Accounting;
import co.edu.uptc.pojo.MeasurementUnit;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;
import co.edu.uptc.util.DateFormatter;
import co.edu.uptc.util.TextValidator;
import co.edu.uptc.view.Constants;
import co.edu.uptc.util.Formatter;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.Logger;

public class Presenter implements PresenterInterface {

    private static final Logger logger = AppLogger.get(Presenter.class);
    private final ModelInterface model;

    public Presenter()                     { this.model = new ModelImplement(); }
    public Presenter(ModelInterface model)  { this.model = model; }

    @Override
    public String addPerson(float id, String name, String lastName, char gender, String birthdate) {
        if (id <= 0) {
            logger.warn("ID de persona inválido — valor recibido: {}", id);
            return "error.person.id.invalid";
        }
        if (!TextValidator.isValidLength(name, Constants.NAME_MIN_LENGTH, Constants.NAME_MAX_LENGTH)) {
            logger.warn("Nombre inválido — valor: '{}' longitud min={} max={}", name, Constants.NAME_MIN_LENGTH, Constants.NAME_MAX_LENGTH);
            return "error.person.name.length";
        }
        if (!TextValidator.isValidLength(lastName, Constants.NAME_MIN_LENGTH, Constants.NAME_MAX_LENGTH)) {
            logger.warn("Apellido inválido — valor: '{}' longitud min={} max={}", lastName, Constants.NAME_MIN_LENGTH, Constants.NAME_MAX_LENGTH);
            return "error.person.lastname.length";
        }
        if (gender != 'M' && gender != 'F') {
            logger.warn("Género inválido — valor recibido: '{}'", gender);
            return "error.person.gender.invalid";
        }
        LocalDate date = DateFormatter.parseDate(birthdate);
        if (date == null) {
            logger.warn("Formato de fecha inválido — valor recibido: '{}'", birthdate);
            return "error.date.format";
        }
        boolean ok = model.addPerson(new Person(id, name.trim(), lastName.trim(), gender, date));
        if (!ok) {
            logger.warn("Intento de agregar persona duplicada — ID: {}", id);
            return "error.person.duplicate";
        }
        return "person.added";
    }

    @Override
    public String dequeuePerson() {
        Person p = model.dequeuePerson();
        if (p == null) {
            logger.warn("Intento de desencolar persona con cola vacía");
            return "error.empty.list";
        }
        return Formatter.formatPerson(p);
    }

    @Override
    public List<String> listPersons() {
        List<Person> persons = model.getAllPersons();
        if (persons.isEmpty()) {
            logger.warn("Intento de listar personas con cola vacía");
            return singleItem("error.empty.list");
        }

        int pageSize = AppConfig.getInt("person.list.page.size", 5);
        int total    = persons.size();
        int pages    = (int) Math.ceil((double) total / pageSize);

        List<String> lines = new ArrayList<>();
        lines.add("person.list.header");
        lines.add(String.format("%-30s %-30s %-8s %s", "NOMBRE", "APELLIDO", "GÉNERO", "EDAD"));
        lines.add("person.list.separator");

        for (int i = 0; i < total; i++) {
            lines.add(Formatter.formatPerson(persons.get(i)));

            boolean endOfPage  = (i + 1) % pageSize == 0;
            boolean lastPerson = (i + 1) == total;

            if (endOfPage && !lastPerson) {
                int currentPage = (i + 1) / pageSize;
                lines.add("person.list.page:" + currentPage + ":" + pages);
            }
        }

        lines.add("person.list.total:" + total);
        return lines;
    }

    @Override
    public String exportPersonsCSV(String fileName) {
        if (model.isPersonQueueEmpty()) {
            logger.warn("Intento de exportar CSV de personas con cola vacía");
            return "error.empty.list";
        }
        try {
            CSVExporter.exportPersons(model.getAllPersons(), fileName);
            return "csv.success";
        } catch (Exception e) {
            logger.error("Error al exportar personas a CSV — archivo: {}", fileName, e);
            return "error.csv.write";
        }
    }

    @Override
    public String addMovement(String description, boolean isIncome, double value, String datetime) {
        if (TextValidator.isBlank(description)) {
            logger.warn("Descripción de movimiento vacía");
            return "error.account.desc.blank";
        }
        if (value <= 0) {
            logger.warn("Valor de movimiento inválido — valor recibido: {}", value);
            return "error.account.value.invalid";
        }
        LocalDateTime ldt = DateFormatter.parseDateTime(datetime);
        if (ldt == null) {
            logger.warn("Formato de fecha y hora inválido — valor recibido: '{}'", datetime);
            return "error.datetime.format";
        }
        boolean ok = model.addMovement(new Accounting(description.trim(), isIncome, value, ldt));
        if (!ok) {
            logger.error("Error inesperado al agregar movimiento contable — desc: '{}'", description);
            return "error.generic";
        }
        return "account.added";
    }

    @Override
    public String popMovement() {
        Accounting a = model.popMovement();
        if (a == null) {
            logger.warn("Intento de desapilar movimiento con pila vacía");
            return "error.empty.list";
        }
        return Formatter.formatMovement(a);
    }

    @Override
    public List<String> listMovements() {
        List<Accounting> movements = model.getAllMovements();
        if (movements.isEmpty()) {
            logger.warn("Intento de listar movimientos con pila vacía");
            return singleItem("error.empty.list");
        }

        List<String> lines = new ArrayList<>();
        lines.add("account.list.header");

        double total = 0;
        for (int i = 0; i < movements.size(); i++) {
            Accounting a = movements.get(i);
            lines.add((i + 1) + ". " + Formatter.formatMovement(a));
            total += a.isMovementType() ? a.getMovementValue() : -a.getMovementValue();
        }

        lines.add("account.list.separator");
        lines.add("account.list.total:" + String.format("%.2f", total));
        return lines;
    }

    @Override
    public String exportMovementsCSV(String fileName) {
        if (model.isMovementStackEmpty()) {
            logger.warn("Intento de exportar CSV de movimientos con pila vacía");
            return "error.empty.list";
        }
        try {
            CSVExporter.exportMovements(model.getAllMovements(), fileName);
            return "csv.success";
        } catch (Exception e) {
            logger.error("Error al exportar movimientos a CSV — archivo: {}", fileName, e);
            return "error.csv.write";
        }
    }

    @Override
    public String addProduct(float id, String description, double price, MeasurementUnit unit) {
        if (id <= 0) {
            logger.warn("ID de producto inválido — valor recibido: {}", id);
            return "error.product.id.invalid";
        }
        if (TextValidator.isBlank(description)) {
            logger.warn("Descripción de producto vacía");
            return "error.product.desc.blank";
        }
        if (price <= 0) {
            logger.warn("Precio de producto inválido — valor recibido: {}", price);
            return "error.product.price.invalid";
        }
        if (price > Constants.MAX_PRICE) {
            logger.warn("Precio de producto supera el máximo — valor: {} máximo: {}", price, Constants.MAX_PRICE);
            return "error.product.price.tooHigh";
        }
        boolean ok = model.addProduct(new Product(id, description, price, unit));
        if (!ok) {
            logger.warn("Intento de agregar producto duplicado — ID: {}", id);
            return "error.product.duplicate";
        }
        return "product.added";
    }

    @Override
    public String popProduct() {
        Product product = model.popProduct();
        if (product == null) {
            logger.warn("Intento de retirar producto con lista vacía");
            return "error.empty.list";
        }
        return "product.removed:" + Formatter.formatProduct(product);
    }

    @Override
    public List<String> listProducts() {
        List<Product> products = model.getAllProducts();
        if (products.isEmpty()) {
            logger.warn("Intento de listar productos con lista vacía");
            return singleItem("error.empty.list");
        }
        List<String> lines = new ArrayList<>();
        lines.add("product.list.header");
        for (int i = 0; i < products.size(); i++)
            lines.add((i + 1) + ". " + Formatter.formatProduct(products.get(i)));
        return lines;
    }

    @Override
    public String exportProductsCSV(String fileName) {
        if (model.isProductListEmpty()) {
            logger.warn("Intento de exportar CSV de productos con lista vacía");
            return "error.empty.list";
        }
        try {
            CSVExporter.exportProducts(model.getAllProducts(), fileName);
            return "csv.success";
        } catch (Exception e) {
            logger.error("Error al exportar productos a CSV — archivo: {}", fileName, e);
            return "error.csv.write";
        }
    }

    private List<String> singleItem(String key) {
        List<String> list = new ArrayList<>();
        list.add(key);
        return list;
    }
}
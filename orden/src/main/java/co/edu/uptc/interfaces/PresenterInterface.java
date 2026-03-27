package co.edu.uptc.interfaces;

import co.edu.uptc.pojo.MeasurementUnit;

import java.util.List;

public interface PresenterInterface {

    String addPerson(float id, String name, String lastName, char gender, String birthdate);
    String dequeuePerson();
    List<String> listPersons();

    String exportPersonsCSV(String fileName);
    String addMovement(String description, boolean isIncome, double value, String datetime);

    String popMovement();
    String popProduct();

    List<String> listMovements();

    String exportMovementsCSV(String fileName);


    String addProduct(float id, String description, double price, MeasurementUnit unit);


    List<String> listProducts();

    String exportProductsCSV(String fileName);
}
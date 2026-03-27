package co.edu.uptc.interfaces;

import co.edu.uptc.pojo.Accounting;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;
import java.util.List;

public interface ModelInterface {

    boolean addPerson(Person person);
    Person dequeuePerson();
    Person peekPerson();
    List<Person> getAllPersons();
    Person findPersonById(float id);
    boolean isPersonQueueEmpty();

    boolean addMovement(Accounting movement);
    Accounting popMovement();
    Accounting peekMovement();
    List<Accounting> getAllMovements();
    boolean isMovementStackEmpty();

    boolean addProduct(Product product);
    Product popProduct();
    boolean updateProduct(Product product);
    List<Product> getAllProducts();
    Product findProductById(float id);
    boolean isProductListEmpty();
}
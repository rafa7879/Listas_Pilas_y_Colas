package co.edu.uptc.model;

import co.edu.uptc.interfaces.ModelInterface;
import co.edu.uptc.model.list.AccountingStack;
import co.edu.uptc.model.list.PersonQueue;
import co.edu.uptc.model.list.ProductDoubleList;
import co.edu.uptc.pojo.Accounting;
import co.edu.uptc.pojo.Person;
import co.edu.uptc.pojo.Product;

import java.util.List;

public class ModelImplement implements ModelInterface {

    private final PersonQueue       personQueue     = new PersonQueue();
    private final AccountingStack   accountingStack = new AccountingStack();
    private final ProductDoubleList productList     = new ProductDoubleList();

    @Override
    public boolean addPerson(Person person) {
        if (person == null) return false;
        if (personQueue.findById(person.getId()) != null) return false;
        personQueue.enqueue(person);
        return true;
    }

    @Override
    public Person dequeuePerson() {
        return personQueue.dequeue();
    }

    @Override
    public Person peekPerson() {
        return personQueue.peek();
    }

    @Override
    public List<Person> getAllPersons() {
        return personQueue.getAll();
    }

    @Override
    public Person findPersonById(float id) {
        return personQueue.findById(id);
    }

    @Override
    public boolean isPersonQueueEmpty() {
        return personQueue.isEmpty();
    }

    @Override
    public boolean addMovement(Accounting movement) {
        if (movement == null) return false;
        accountingStack.push(movement);
        return true;
    }

    @Override
    public Accounting popMovement() {
        return accountingStack.pop();
    }

    @Override
    public Accounting peekMovement() {
        return accountingStack.peek();
    }

    @Override
    public List<Accounting> getAllMovements() {
        return accountingStack.getAll();
    }

    @Override
    public boolean isMovementStackEmpty() {
        return accountingStack.isEmpty();
    }

    @Override
    public boolean addProduct(Product product) {
        if (product == null) return false;
        if (productList.findById(product.getId()) != null) return false;
        productList.addLast(product);
        return true;
    }

    @Override
    public Product popProduct() {
        return productList.removeLast();
    }

    @Override
    public boolean updateProduct(Product product) {
        if (product == null) return false;
        return productList.update(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productList.getAll();
    }

    @Override
    public Product findProductById(float id) {
        return productList.findById(id);
    }

    @Override
    public boolean isProductListEmpty() {
        return productList.isEmpty();
    }
}
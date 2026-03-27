package co.edu.uptc.model.list;

import co.edu.uptc.pojo.Person;
import java.util.ArrayList;
import java.util.List;

public class PersonQueue {

    private static class Node {
        Person value;
        Node   next;
        Node(Person value) { this.value = value; }
    }

    private Node head = null;  
    private Node tail = null;   
    private int  size = 0;

    public void enqueue(Person person) {
        Node newNode = new Node(person);
        if (tail == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    public Person dequeue() {
        if (isEmpty()) return null;
        Person value = head.value;
        head = head.next;
        if (head == null) tail = null;
        size--;
        return value;
    }

    public Person peek() {
        return isEmpty() ? null : head.value;
    }

    public boolean isEmpty() { return head == null; }
    public int     size()    { return size; }

    public List<Person> getAll() {
        List<Person> list = new ArrayList<>();
        Node aux = head;
        while (aux != null) {
            list.add(aux.value);
            aux = aux.next;
        }
        return list;
    }

    public Person findById(float id) {
        Node aux = head;
        while (aux != null) {
            if (aux.value.getId() == id) return aux.value;
            aux = aux.next;
        }
        return null;
    }
}
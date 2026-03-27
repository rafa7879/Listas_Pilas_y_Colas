package co.edu.uptc.model.list;

import co.edu.uptc.pojo.Product;
import java.util.ArrayList;
import java.util.List;


public class ProductDoubleList {
    private static class Node {
        Product value;
        Node    next;
        Node    previous;
        Node(Product value) { this.value = value; }
    }

    private Node head = null;
    private Node tail = null;
    private int  size = 0;


    public void addFirst(Product product) {
        Node newNode = new Node(product);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next  = head;
            head.previous = newNode;
            head          = newNode;
        }
        size++;
    }

    public void addLast(Product product) {
        Node newNode = new Node(product);
        if (tail == null) {
            head = tail = newNode;
        } else {
            newNode.previous = tail;
            tail.next        = newNode;
            tail             = newNode;
        }
        size++;
    }


    public Product removeLast() {
        if (isEmpty()) return null;
        Product value = tail.value;
        unlink(tail);
        size--;
        return value;
    }

    public boolean removeById(float id) {
        Node aux = head;
        while (aux != null) {
            if (aux.value.getId() == id) {
                unlink(aux);
                size--;
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    private void unlink(Node node) {
        if (node.previous != null) node.previous.next = node.next;
        else head = node.next;         

        if (node.next != null) node.next.previous = node.previous;
        else tail = node.previous;     
    }


    public Product findById(float id) {
        Node aux = head;
        while (aux != null) {
            if (aux.value.getId() == id) return aux.value;
            aux = aux.next;
        }
        return null;
    }
    public boolean update(Product updated) {
        Node aux = head;
        while (aux != null) {
            if (aux.value.getId() == updated.getId()) {
                aux.value = updated;
                return true;
            }
            aux = aux.next;
        }
        return false;
    }

    public boolean isEmpty() { return head == null; }
    public int     size()    { return size; }

    public List<Product> getAll() {
        List<Product> list = new ArrayList<>();
        Node aux = head;
        while (aux != null) {
            list.add(aux.value);
            aux = aux.next;
        }
        return list;
    }

    public List<Product> getAllReverse() {
        List<Product> list = new ArrayList<>();
        Node aux = tail;
        while (aux != null) {
            list.add(aux.value);
            aux = aux.previous;
        }
        return list;
    }
}
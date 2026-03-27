package co.edu.uptc.model.list;

import co.edu.uptc.pojo.Accounting;
import java.util.ArrayList;
import java.util.List;


public class AccountingStack {


    private static class Node {
        Accounting value;
        Node       below;   
        Node(Accounting value, Node below) {
            this.value = value;
            this.below = below;
        }
    }

    private Node top  = null;   
    private int  size = 0;

    public void push(Accounting movement) {
        top = new Node(movement, top);
        size++;
    }


    public Accounting pop() {
        if (isEmpty()) return null;
        Accounting value = top.value;
        top = top.below;
        size--;
        return value;
    }

    public Accounting peek() {
        return isEmpty() ? null : top.value;
    }

    public boolean isEmpty() { return top == null; }
    public int     size()    { return size; }

    public List<Accounting> getAll() {
        List<Accounting> list = new ArrayList<>();
        Node aux = top;
        while (aux != null) {
            list.add(aux.value);
            aux = aux.below;
        }
        return list;
    }
}
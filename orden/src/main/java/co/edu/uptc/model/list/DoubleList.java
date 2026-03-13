package co.edu.uptc.model.list;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;

public class DoubleList <T>{

@AllArgsConstructor
public class Node <T> {
    private T value;
    private Node next;
    private Node previous;
}

    private Node head = null;
    private Node tail = null;

    private boolean addIfHeaderEmpty(T value){
        if(head == null){
            head = new Node(value,null,null);
            tail=head;
            return true;
        }return false;

    }

    public void addFirst(T value){
        if(addIfHeaderEmpty(value))return;
            Node newNode=new Node (value,head,null);
            head.previous = newNode;
            head =newNode;
        }

    public void addLast(T value){
        if(addIfHeaderEmpty(value))return;
            Node newNode=new Node (value,null,tail);
            tail.next = newNode;
            tail =newNode;
        }

    public List<T> getAllList() {
        Node<T> aux = head;
        List<T> auxList = new ArrayList<>();
        while (aux != null) {
            auxList.add(aux.value);
            aux = aux.next;
        }
        return auxList;
    }
}

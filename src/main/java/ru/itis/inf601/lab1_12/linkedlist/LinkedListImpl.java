package ru.itis.inf601.lab1_12.linkedlist;

public class LinkedListImpl implements ILinkedList {
    private Node first;
    public LinkedListImpl(Node first) {
        this.first = first;
    }
    public Node getFirst() {
        return first;
    }
    @Override
    public int size() {
        int i = 0;
        Node curr = first;
        if (first == null) {
            return 0;
        }
        while (curr.getNext()!=null) {
            i += 1;
            curr = curr.getNext();
        }
        return i+1;
    }
    @Override
    public int get(int position) {
        int i = 0;
        Node curr = first;
        while (curr.getNext()!=null){
            if (position==i){
                return curr.getValue();
            }
            i++;
            curr = curr.getNext();
        }
        return -1;
    }

    @Override
    public void add(int value, int position){
        Node newNode = new Node(value);
        Node current = first;
        int i = 0;
        if (position == 0) {
            newNode.setNext(first);
            first = newNode;
            return;
        }
        while (current.getNext().getNext()!=null) {
            if (i == position-1) {
                Node nxt = current.getNext();
                current.setNext(newNode);
                newNode.setNext(nxt);
                return;
            }
            current = current.getNext();
            i+=1;
        }
        if (size()-1 ==position) {
            current.getNext().setNext(newNode);
        }
    }

    @Override
    public int pop() {
        if (first.getNext()==null) {
            int res = first.getValue();
            first=null;
            return res;
        }
        Node current = first;
        while (current.getNext().getNext()!=null) {
            current = current.getNext();
        }
        int res = current.getNext().getValue();
        current.setNext(null);
        return res;
    }

    @Override
    public void delete(int position){
        if (first == null || position < 0 || position >= size()) {
            return;
        }
        if (position == 0){
            first = first.getNext();
            return;
        }
        int i = 0;
        Node curr = first;
        while (curr.getNext().getNext()!=null) {
            if (i == position-1) {
                curr.setNext(curr.getNext().getNext());
                return;
            }
            curr = curr.getNext();
            i+=1;

        }
        if (position == size() - 1) {
            curr.setNext(null);
        }
    }


}
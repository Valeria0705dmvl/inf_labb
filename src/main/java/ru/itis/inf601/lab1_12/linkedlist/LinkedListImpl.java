package ru.itis.inf601.lab1_12.linkedlist;

public class LinkedListImpl implements ILinkedList {
    private Node first;
    private Node last;
    private int size;

    public LinkedListImpl() {
        first = null;
        last = null;
    }
    @Override
    public int size() {
        return size;
    }
    @Override
    public int get(int position) {
        if (position>=size || position <0){
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        } else {
            Node current = first;
            int i = 0;

            while (i < position) {
                current = current.getNext();
                i++;
            }
            return current.getValue();
        }
    }
    @Override
    public void add(int value) {
        Node newNode = new Node(value);
        if (size == 0) {
            first = newNode;
            last = newNode;
        } else {
            last.setNext(newNode);
            last = newNode;
        }
        size++;
    }

    @Override
    public void add(int value, int position) {
        if (position > size || position < 0){
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        }
        Node newNode = new Node(value);
        if (first == null) {
            first = newNode;
            last = newNode;
        } else if (position == size){
            last.setNext(newNode);
            last = newNode;
        } else {
            Node current = first;
            for (int i = 0; i < position-1; i++){
                current = current.getNext();
            }
            Node temp = current.getNext();
            current.setNext(newNode);
            current.getNext().setNext(temp);

        }
        size++;
        System.out.println("added the item with value of " + value + " on position "+position);
    }

    @Override
    public void delete(int position) {
        if (position < 0 || position >= size) {
            throw new IndexOutOfBoundsException("такого индекса в массиве нет");
        }
        if (size == 1) {
            first = null;
            last = null;
        } else if (position == 0){
            first = first.getNext();
        } else {
            Node current = first;
            int i = 0;
            while (i < position - 1) {
                current = current.getNext();
                i++;
            }
            if (position == size - 1) {
                last = current;
            }
            current.setNext(current.getNext().getNext());
        }
        size--;
        System.out.println("deleted the item on position" + position);
    }

    @Override
    public int pop() {
        if (size == 0){
            throw new EmptyListException("операция невозможна, список пустой");
        } else {
            Node current = last;
            int value = current.getValue();
            delete(size - 1);
            return value;
        }
    }

    @Override
    public String toString() {
        String res = "";
        Node curr = first;
        for (int i = 0; i < size; i++) {
            res = res + " " + String.valueOf(curr.getValue());
            curr = curr.getNext();
        }
        return res;
    }
}
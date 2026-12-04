package ru.itis.inf601.lab1_12.linkedlist;

public class Node {
    private int value;
    private Node next;
    public Node(int value) {
        this.value = value;
    }
    public int getValue() {
        return value;
    }
    public Node getNext() {
        return next;
    }
    public  void setValue(int v){
        this.value = v;
    }
    public void setNext(Node n){
        this.next = n;
    }
    @Override
    public String toString() {
        return String.valueOf(value);
    }
}

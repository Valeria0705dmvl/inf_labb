package ru.itis.inf601.lab1_12.linkedlist;

public class Main {
    static void main() {

//        Node node1= new Node(10);
        LinkedListImpl list = new LinkedListImpl();
        try {
            list.pop();
        } catch (EmptyListException e){
            System.out.println("операция невозможна, список пустой");
        }
        try {
            list.add(1);
            list.add(1);
            list.push(2);
            list.add(3, 1);
            list.add(4, 3);
            list.add(5, 0);
            list.add(7, 0);
            list.delete(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("такого индекса в массиве нет");
        }
        System.out.println(list.toString());


    }
}

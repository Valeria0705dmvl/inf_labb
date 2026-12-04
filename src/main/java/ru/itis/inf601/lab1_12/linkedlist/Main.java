package ru.itis.inf601.lab1_12.linkedlist;

public class Main {
    static void main() {

        Node node1= new Node(10);
        LinkedListImpl list = new LinkedListImpl(node1);
        Node node2 = new Node(20);
        node1.setNext(node2);
        Node node3 = new Node(30);
        node2.setNext(node3);



//        list.delete(0);
//        System.out.println(list.size());
//        list.add(11, 1);
//        list.push(34);
//        list.delete(1);
//        System.out.println(list.get(1));


//        for (int i =0; i<4;++i){
//            System.out.println(current);
//            current=current.getNext();
//        }
//        current = node1;
//        while (current.getNext()!=null) {
//            current = current.getNext();
//        }
//        Node newNode = new Node(5);
//        current.setNext(newNode);
//        current = node1;
        Node current = list.getFirst();
        while (current!=null) {
            System.out.println(current);
            current = current.getNext();
        }


    }
}

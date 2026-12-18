package ru.itis.inf601.my_labs.controlTASK3;

public class Main {
    public static void main(String[] args) {
        ChainElement[] list = {
                new ChainElement(1),
                new ChainElement(2),
                new ChainElement(3),
                new ChainElement(4),
                new ChainElement(5)
        };
        for (int i = 0; i < list.length-1; i++) {
            list[i].setNext(list[i+1]);
            list[i+1].setPrevious(list[i]);
        }
        int[] message = list[0].encode("Hello World".toCharArray());
        ChainElement current = list[0];
        while (current != null) {
            current.setValue(message);
            String value = current.getValue();
            message = current.encode(value.toCharArray());
            if (current.getNext()==null){
                System.out.println(value);
                break;
            }
            current = current.getNext();
        }
    }
}

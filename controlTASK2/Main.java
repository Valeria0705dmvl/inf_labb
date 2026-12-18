package ru.itis.inf601.my_labs.controlTASK2;

public class Main {
    public static void main(String[] args) {
        RingElement[] list = {
                new RingElement(1),
                new RingElement(2),
                new RingElement(3),
                new RingElement(4),
                new RingElement(5)
        };
        for (int i = 0; i < list.length-1;i++) {
            list[i].setNext(list[i+1]);
        }
        list[list.length-1].setNext(list[0]);
        RingElement current = list[0];
        RingElement previous = list[list.length-1];
        while (current != null) {
            RingElement next = current.getNext();
            current.decrease();
            System.out.println(current.getValue());
            if (Math.abs(current.getValue()) < 0.001){
                if (current == next) {
                    current = null;
                } else {
                    previous.setNext(next);
                    current = next;
                }
            } else {
                previous = current;
                current = next;
            }
        }
        System.out.println("the  array is empty");
    }

}
//package ru.itis.inf601.my_labs.controlTASK2;

//public class Main {
//    public static void main(String[] args) {
//
//        RingElement[] list = {
//                new RingElement(1),
//                new RingElement(2),
//                new RingElement(3),
//                new RingElement(4),
//                new RingElement(5)
//        };
//
//        int size = list.length;
//
//        // Создаём кольцевой список
//        for (int i = 0; i < size - 1; i++) {
//            list[i].setNext(list[i + 1]);
//        }
//
//        list[size - 1].setNext(list[0]);
//
//        RingElement current = list[0];
//        RingElement previous = list[size - 1];
//
//        while (current != null) {
//
//            RingElement next = current.getNext();
//
//            current.decrease();
//            System.out.println(current.getValue());
//
//            if (Math.abs(current.getValue()) < 0.001) {
//
//                RingElement deleted = current;
//
//                // Удаляем из связного списка
//                if (current == next) {
//                    current = null;
//                } else {
//                    previous.setNext(next);
//                    current = next;
//                }
//
//                // Удаляем из массива
//                for (int i = 0; i < size; i++) {
//                    if (list[i] == deleted) {
//
//                        for (int j = i; j < size - 1; j++) {
//                            list[j] = list[j + 1];
//                        }
//
//                        list[size - 1] = null;
//                        size--;
//                        break;
//                    }
//                }
//
//            } else {
//                previous = current;
//                current = next;
//            }
//        }
//
//        System.out.println("Массив и связный список пусты!");
//    }
//}

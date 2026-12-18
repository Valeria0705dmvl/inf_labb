package ru.itis.inf601.my_labs.controlWorkTASK1;

public class Main {
    public static void main(String[] args) {
        ChainElementImpl[] list = {
                new ChainElementImpl(1),
                new ChainElementImpl(22),
                new ChainElementImpl(333),
                new ChainElementImpl(4444444),
                new ChainElementImpl(55555),
        };
        for (int i = 0; i < list.length - 1; i++) {
            list[i].setNext(list[i + 1]);
            list[i + 1].setPrevious(list[i]);
        }
        int level = 0;
        ChainElementImpl current = list[0];
        while (current.getNext() != null) {
            if (current.toString().length() > level) {
                level = current.toString().length();
            }
            current = current.getNext();
        }
        for (int i = level; i > 0; i--) {
            ChainElementImpl element = current;
            String r = "";
            while (element.getPrevious() != null) {
                if (element.toString().length() >= i) {
                    r += "*";
                } else {
                    r += " ";
                }
                element = element.getPrevious();
            }
            System.out.println(r);
        }
        System.out.println(level);
//        for (int i =0; i<list.length; i++) {
//            if (list[i].toString().length() > level) {
//                level = list[i].toString().length();
//            }
//        }
//        for (int j = level; j > 0; j--) {
//            String r = "";
//            for (int i = list.length; i > 0; i--) {
//                if (list[i-1].toString().length() >= j){
//                    r += "* ";
//                } else {
//                    r += " ";
//                }
//            }
//            System.out.println(r);
//        }
//        System.out.println(level);
//    }
        while (current != null){
            System.out.print(current.toString()+", ");
            current = current.getPrevious();
        }
    }
}

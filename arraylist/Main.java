package ru.itis.inf601.my_labs.arraylist;

public class Main {
    public static void main(String[] args) {
        ArrayListImpl myArray = new ArrayListImpl();
        try {
            myArray.add(1, 0);
            myArray.add(2);
            myArray.push(3);
            myArray.add(4);
            myArray.delete(0);
            System.out.println(myArray.toString());
        } catch (IndexOutOfBoundsException | EmptyListException e) {
            System.out.println(e);
        }

    }
}

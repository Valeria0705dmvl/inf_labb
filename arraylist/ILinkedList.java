package ru.itis.inf601.my_labs.arraylist;

public interface ILinkedList {
    int size();
    int get(int position) throws IndexOutOfBoundsException;
    void add(int value, int position) throws IndexOutOfBoundsException; // добавление в указанную позицию
    void delete(int position) throws IndexOutOfBoundsException;
    int pop() throws EmptyListException; // вернуть последний элемент, и удалить его из списка
    void add(int value); // добавление в конец

    default void push(int value) {
        add(value);
    }
}

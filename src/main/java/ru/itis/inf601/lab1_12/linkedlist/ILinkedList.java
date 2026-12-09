package ru.itis.inf601.lab1_12.linkedlist;

public interface ILinkedList {
    int size();
    int get(int position);
    void add(int value, int position); // добавление в указанную позицию счет с нуля
    void delete(int position);
    void add(int value);
    int pop(); // вернуть последний элемент, и удалить его из списка
    default void push(int value) {
        add(value, size());
    }

}
package ru.itis.inf601.my_labs.arraylist;

public class EmptyListException extends RuntimeException {
    public EmptyListException(String message) {
        super(message);
    }
    public EmptyListException() {
        super();
    }
}
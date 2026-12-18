package ru.itis.inf601.my_labs.controlTASK3;

public interface ICrypto {
    int[] encode(char[] array);
    char[] decode(int[] array);
}

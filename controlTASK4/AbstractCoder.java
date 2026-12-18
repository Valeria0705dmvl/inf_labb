package ru.itis.inf601.my_labs.controlTASK4;

public abstract class AbstractCoder {
    public abstract String encode(byte[] array) throws NotGoodLengthOfArray;
    public abstract byte[] decode(String str);
}

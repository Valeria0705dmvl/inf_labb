package ru.itis.inf601.my_labs.controlTASK3;

public interface IChainElement {
    String getValue();
    void setValue(int[] arr);
    ChainElement getNext();
    ChainElement getPrevious();
}

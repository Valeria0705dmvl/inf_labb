package ru.itis.inf601.my_labs.controlWorkTASK1;

public interface IChainElement {
    String toString();
    ChainElementImpl getNext();
    ChainElementImpl getPrevious();
}

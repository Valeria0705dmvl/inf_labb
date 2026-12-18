package ru.itis.inf601.my_labs.controlWorkTASK1;

public class ChainElementImpl implements IChainElement {
    private int value;
    private ChainElementImpl next = null;
    private ChainElementImpl previous = null;

    public ChainElementImpl(int value) {
        this.value = value;
    }

    @Override
    public String toString(){
        return String.valueOf(value);
    }
    @Override
    public ChainElementImpl getNext() {
        return next;
    }
    @Override
    public ChainElementImpl getPrevious() {
        return previous;
    }
    public void setNext(ChainElementImpl n) {
        next = n;
    }
    public void setPrevious(ChainElementImpl p) {
        previous = p;
    }
    public void setValue(int v) {
        value = v;
    }
}

package ru.itis.inf601.my_labs.controlTASK2;

public class RingElement implements IRingElement{
    double value;
    RingElement next = null;

    public RingElement(int value){
        this.value = value;    }
    public void setNext(RingElement n){
        next = n;
    }
    @Override
    public double getValue(){
        return value;
    }
    @Override
    public RingElement getNext(){
        return next;
    }
    @Override
    public void decrease(){
        value = (double)(value) / 2;
    }
}

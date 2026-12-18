package ru.itis.inf601.my_labs.controlTASK3;

public class ChainElement implements IChainElement, ICrypto{
    private int number;
    private String value;
    private ChainElement next = null;
    private ChainElement previous = null;

    public ChainElement(int number){
        this.number = number;
    }
    @Override
    public String getValue(){
        return value;
    }
    @Override
    public void setValue(int[] arr){
        String text = new String(decode(arr));
        text += number;
        value = text;
    }
    @Override
    public ChainElement getNext(){
        return next;
    }
    @Override
    public ChainElement getPrevious(){
        return previous;
    }
    public void setNext(ChainElement n){
        next = n;
    }
    public void setPrevious(ChainElement p){
        previous = p;
    }
    @Override
    public int[] encode(char[] array){
        int[] res = new int[array.length];
        for (int i =0; i < array.length; i++) {
            res[i] = array[i]^ 0xABC;
        }
        return res;
    }
    @Override
    public char[] decode(int[] array){
        char[] res = new char[array.length];
        for (int i =0; i < array.length; i++) {
            res[i] = (char)(array[i]^ 0xABC);
        }
        return res;
    }
}

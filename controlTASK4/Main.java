package ru.itis.inf601.my_labs.controlTASK4;

public class Main {
    public static void main(String[] args) {
        HexEncoder coder = new HexEncoder();
        try {
            byte[] arr = {5, 6, 8, 9, 0, 5, 124, 1};
            String encoded = coder.encode(arr);
            System.out.println(encoded);
            System.out.println(coder.toString(coder.decode(encoded)));
            String s = "23e32whdbekwger0";
            System.out.println(coder.toString(coder.decode(s)));
        } catch (NotGoodLengthOfArray | NumberFormatException e) {
            System.out.println(e);
        }
    }
}
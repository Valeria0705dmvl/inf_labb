package ru.itis.inf601.lab1_12.payment;

public class PayByCard implements IPaymentSystem{
    private String cartNumber;
    public PayByCard(String cartNumber) {
        this.cartNumber = cartNumber;

    }
    @Override
    public void pay(int sum, String account) {
        System.out.println("осущ платеж в размере: " + sum + " из счета: " +cartNumber);

    }
}

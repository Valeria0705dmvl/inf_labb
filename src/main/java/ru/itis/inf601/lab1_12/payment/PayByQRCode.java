package ru.itis.inf601.lab1_12.payment;

public class PayByQRCode implements IPaymentSystem {
    private String phoneNumber;
    private String bankName;
    public PayByQRCode(String phoneNumber, String bankName){
        this.phoneNumber = phoneNumber;
        this.bankName = bankName;
    }
    @Override
    public void pay(int sum, String account) {
        System.out.println("осущ платеж в размере: " + sum + " из счета: " +phoneNumber + " из банка "+ bankName);
    }

}

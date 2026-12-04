package ru.itis.inf601.lab1_12.payment;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("введите сумму платежа");
        int sum = scanner.nextInt();
        String account = scanner.nextLine();
        System.out.println("выберите способ оплаты 1 -карта 2-кр код ");
        int payMethod = scanner.nextInt();
        IPaymentSystem paymentSystem = null;
        switch (payMethod) {
            case 1:
                System.out.println("введите номер карты: ");
                String card = scanner.nextLine();
                paymentSystem = new PayByCard(card);
                break;
            case 2:
                System.out.println("номер телефона ");
                String phoneNumber = scanner.nextLine();
                System.out.println("имя банка ");
                String bankName = scanner.nextLine();
                paymentSystem = new PayByQRCode(phoneNumber, bankName);
                break;
        }
        PayService paymentService = new PayService(paymentSystem);
        paymentService.paySum(sum, account);

    }

}
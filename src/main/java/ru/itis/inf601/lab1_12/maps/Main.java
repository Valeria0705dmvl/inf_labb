package ru.itis.inf601.lab1_12.maps;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CalculateRoat calculator = null;
        Scanner scanner = new Scanner(System.in);
        System.out.println("откуда ");
        String start = scanner.nextLine();
        System.out.println("куда ");
        String end = scanner.nextLine();
        System.out.println("как (123)");
        int select = scanner.nextInt();
        switch(select) {
            case 2:
                calculator = new OnBus();
                break;
            case 3:
                calculator = new OnFoot();
                break;
        }
        MapService mapService = new MapService(calculator);
        RouteData result = mapService.calculateRoute(start, end);
        System.out.println("your trip " + result.getCost() + " " + result.getTime());
        }
    }


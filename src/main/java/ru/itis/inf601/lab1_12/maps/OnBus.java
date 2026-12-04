package ru.itis.inf601.lab1_12.maps;

public class OnBus implements CalculateRoat{
    @Override
    public RouteData calculate(String start, String end) {
        return new RouteData(300, 20);
    }
}

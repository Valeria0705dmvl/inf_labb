package ru.itis.inf601.lab1_12.maps;

public class MapService {
    public CalculateRoat calculateRoat;
    public MapService(CalculateRoat calculateRoat) {
        this.calculateRoat = calculateRoat;
    }
    public RouteData calculateRoute(String start, String end) {
        return calculateRoat.calculate(start, end);
    }

}

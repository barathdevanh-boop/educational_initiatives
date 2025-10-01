package com.designpatterns.structural.adapter;
public class TemperatureSensorFahrenheit {
    private final double tempF;
    public TemperatureSensorFahrenheit(double tempF) { this.tempF = tempF; }
    public double getTemperatureFahrenheit() { return tempF; }
}

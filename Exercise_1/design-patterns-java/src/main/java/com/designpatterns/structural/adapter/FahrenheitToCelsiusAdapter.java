package com.designpatterns.structural.adapter;
public class FahrenheitToCelsiusAdapter implements TemperatureSensorCelsius {
    private final TemperatureSensorFahrenheit adaptee;
    public FahrenheitToCelsiusAdapter(TemperatureSensorFahrenheit adaptee) { if (adaptee == null) throw new IllegalArgumentException("adaptee required"); this.adaptee = adaptee; }
    @Override public double getTemperatureCelsius() { return (adaptee.getTemperatureFahrenheit() - 32.0) * 5.0 / 9.0; }
}

package com.designpatterns.structural.adapter;
public class AdapterDemo {
    public static void runDemo() {
        TemperatureSensorFahrenheit sensorF = new TemperatureSensorFahrenheit(86.0);
        TemperatureSensorCelsius sensorC = new FahrenheitToCelsiusAdapter(sensorF);
        System.out.printf("Fahrenheit: %.2f, Celsius via adapter: %.2f\n", sensorF.getTemperatureFahrenheit(), sensorC.getTemperatureCelsius());
    }
}

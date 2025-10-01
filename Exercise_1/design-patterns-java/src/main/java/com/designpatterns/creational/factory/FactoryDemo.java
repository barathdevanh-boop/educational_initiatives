package com.designpatterns.creational.factory;
public class FactoryDemo {
    public static void runDemo() {
        Vehicle v1 = VehicleFactory.createVehicle("car", "Tesla Model 3");
        Vehicle v2 = VehicleFactory.createVehicle("bike", "Ducati Monster");
        System.out.println(v1.info());
        System.out.println(v2.info());
    }
}

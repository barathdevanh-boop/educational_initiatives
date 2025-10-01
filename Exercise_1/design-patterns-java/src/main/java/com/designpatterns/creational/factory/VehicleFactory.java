package com.designpatterns.creational.factory;
public final class VehicleFactory {
    private VehicleFactory() {}
    public static Vehicle createVehicle(String type, String model) {
        if (type == null || model == null) throw new IllegalArgumentException("type and model required");
        switch (type.toLowerCase().trim()) {
            case "car": return new Car(model);
            case "bike": return new Bike(model);
            default: throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}

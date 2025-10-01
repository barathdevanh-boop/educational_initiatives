package com.designpatterns.creational.factory;
public class Car implements Vehicle {
    private final String model;
    public Car(String model) { if (model == null || model.isEmpty()) throw new IllegalArgumentException("model required"); this.model = model; }
    @Override public String info() { return "Car: " + model; }
}

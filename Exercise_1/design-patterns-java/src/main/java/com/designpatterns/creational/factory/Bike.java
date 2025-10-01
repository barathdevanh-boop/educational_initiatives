package com.designpatterns.creational.factory;
public class Bike implements Vehicle {
    private final String model;
    public Bike(String model) { if (model == null || model.isEmpty()) throw new IllegalArgumentException("model required"); this.model = model; }
    @Override public String info() { return "Bike: " + model; }
}

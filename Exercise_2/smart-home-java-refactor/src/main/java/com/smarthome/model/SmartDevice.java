package com.smarthome.model;
public abstract class SmartDevice {
    protected final int id;
    public SmartDevice(int id) {
        if (id <= 0) throw new IllegalArgumentException("id must be positive");
        this.id = id;
    }
    public int getId() { return id; }
    public abstract String status();
}

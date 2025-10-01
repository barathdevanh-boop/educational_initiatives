package com.smarthome.hub;
public class Trigger {
    private final String condition;
    private final String action;
    public Trigger(String condition, String action) {
        if (condition == null || action == null) throw new IllegalArgumentException("condition and action required");
        this.condition = condition;
        this.action = action;
    }
    @Override
    public String toString() {
        return "{condition: \"" + condition + "\", action: \"" + action + "\"}";
    }
}

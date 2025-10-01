package com.designpatterns.behavioral.command;
import java.util.logging.Logger;
public class Light {
    private static final Logger LOGGER = Logger.getLogger(Light.class.getName());
    private final String id;
    private boolean on = false;
    public Light(String id) { if (id == null || id.isEmpty()) throw new IllegalArgumentException("id required"); this.id = id; }
    public void turnOn() { on = true; LOGGER.info("Light " + id + " turned ON"); System.out.println("Light " + id + " is ON"); }
    public void turnOff() { on = false; LOGGER.info("Light " + id + " turned OFF"); System.out.println("Light " + id + " is OFF"); }
    public boolean isOn() { return on; }
}

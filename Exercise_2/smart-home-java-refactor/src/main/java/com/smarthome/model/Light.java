package com.smarthome.model;
import com.smarthome.hub.HubObserver;
import java.util.logging.Logger;
public class Light extends SmartDevice implements HubObserver {
    private static final Logger LOGGER = Logger.getLogger(Light.class.getName());
    private volatile boolean isOn = false;
    public Light(int id) { super(id); }
    public synchronized void turnOn() {
        if (!isOn) { isOn = true; LOGGER.info("Light " + id + " turned ON"); }
    }
    public synchronized void turnOff() {
        if (isOn) { isOn = false; LOGGER.info("Light " + id + " turned OFF"); }
    }
    @Override
    public String status() { return "Light " + id + " is " + (isOn ? "On" : "Off") + "."; }
    @Override
    public void update(String event, Object data) {
        if ("temperature".equals(event) && data instanceof Integer) {
            int temp = (int) data;
            // simple rule: turn off if temp > 75
            if (temp > 75 && isOn) {
                LOGGER.info("[Trigger] Temperature " + temp + " > 75 -> turning off Light " + id);
                turnOff();
            }
        }
    }
}

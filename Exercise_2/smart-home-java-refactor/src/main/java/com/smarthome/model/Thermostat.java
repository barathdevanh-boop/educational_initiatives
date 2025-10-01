package com.smarthome.model;
import com.smarthome.hub.SmartHub;
import java.util.logging.Logger;
public class Thermostat extends SmartDevice {
    private static final Logger LOGGER = Logger.getLogger(Thermostat.class.getName());
    private volatile int temperature;
    private SmartHub hub;
    public Thermostat(int id, int temperature) {
        super(id);
        this.temperature = temperature;
    }
    public void setHub(SmartHub hub) { this.hub = hub; }
    public int getTemperature() { return temperature; }
    public void setTemperature(int t) {
        this.temperature = t;
        LOGGER.info("Thermostat " + id + " temperature set to " + t);
        if (hub != null) {
            try {
                hub.notifyObservers("temperature", t);
            } catch (Exception ex) {
                LOGGER.warning("Failed to notify observers: " + ex.getMessage());
            }
        }
    }
    @Override
    public String status() { return "Thermostat " + id + " is set to " + temperature + "°."; }
}

package com.smarthome.hub;
import com.smarthome.model.SmartDevice;
import com.smarthome.model.Light;
import com.smarthome.model.Thermostat;
import com.smarthome.model.DoorLock;
import com.smarthome.proxy.DeviceProxy;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
public class SmartHub {
    private static final Logger LOGGER = Logger.getLogger(SmartHub.class.getName());
    private final Map<Integer, DeviceProxy> devices = new HashMap<>();
    private final List<HubObserver> observers = new CopyOnWriteArrayList<>();
    private final List<Schedule> schedules = new ArrayList<>();
    private final List<Trigger> triggers = new ArrayList<>();
    public synchronized void addDevice(SmartDevice device, boolean authorized) {
        if (device == null) throw new IllegalArgumentException("device cannot be null");
        DeviceProxy proxy = new DeviceProxy(device, authorized);
        devices.put(device.getId(), proxy);
        if (device instanceof HubObserver) observers.add((HubObserver)device);
        if (device instanceof Thermostat) ((Thermostat)device).setHub(this);
        LOGGER.info("Added device id=" + device.getId());
    }
    public synchronized void removeDevice(int id) {
        devices.remove(id);
        observers.removeIf(o -> {
            if (o instanceof SmartDevice) return ((SmartDevice)o).getId() == id;
            return false;
        });
        LOGGER.info("Removed device id=" + id);
    }
    public SmartDevice getDevice(int id) {
        DeviceProxy p = devices.get(id);
        if (p == null) return null;
        try { return p.getRealDevice(); } catch (SecurityException se) {
            LOGGER.warning(se.getMessage());
            return null;
        }
    }
    public void notifyObservers(String event, Object data) {
        for (HubObserver o : observers) {
            try { o.update(event, data); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }
    public void turnOn(int id) {
        SmartDevice d = getDevice(id);
        if (d instanceof Light) ((Light)d).turnOn();
        else if (d instanceof DoorLock) ((DoorLock)d).unlock();
        else LOGGER.info("turnOn unsupported for device " + id);
    }
    public void turnOff(int id) {
        SmartDevice d = getDevice(id);
        if (d instanceof Light) ((Light)d).turnOff();
        else if (d instanceof DoorLock) ((DoorLock)d).lock();
        else LOGGER.info("turnOff unsupported for device " + id);
    }
    public void setTemperature(int id, int t) {
        SmartDevice d = getDevice(id);
        if (d instanceof Thermostat) ((Thermostat)d).setTemperature(t);
        else LOGGER.info("setTemperature: device " + id + " is not a thermostat");
    }
    public synchronized void addSchedule(Schedule s) { schedules.add(s); LOGGER.info("Added schedule: " + s); }
    public synchronized List<Schedule> getSchedules() { return Collections.unmodifiableList(schedules); }
    public synchronized void addTrigger(Trigger t) { triggers.add(t); LOGGER.info("Added trigger: " + t); }
    public synchronized List<Trigger> getTriggers() { return Collections.unmodifiableList(triggers); }
    public void statusReport() {
        LOGGER.info("---- Status Report ----");
        for (DeviceProxy p : devices.values()) {
            try { LOGGER.info(p.status()); } catch (SecurityException se) { LOGGER.warning(se.getMessage()); }
        }
    }
}

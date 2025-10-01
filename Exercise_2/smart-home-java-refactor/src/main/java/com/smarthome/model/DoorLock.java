package com.smarthome.model;
import java.util.logging.Logger;
public class DoorLock extends SmartDevice {
    private static final Logger LOGGER = Logger.getLogger(DoorLock.class.getName());
    private volatile boolean locked = true;
    public DoorLock(int id) { super(id); }
    public synchronized void lock() { if (!locked) { locked = true; LOGGER.info("Door " + id + " locked"); } }
    public synchronized void unlock() { if (locked) { locked = false; LOGGER.info("Door " + id + " unlocked"); } }
    @Override
    public String status() { return "Door " + id + " is " + (locked ? "Locked" : "Unlocked") + "."; }
}

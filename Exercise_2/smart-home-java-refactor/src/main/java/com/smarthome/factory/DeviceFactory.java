package com.smarthome.factory;
import com.smarthome.model.*;
public final class DeviceFactory {
    private DeviceFactory() {}
    public static SmartDevice createDevice(int id, String type) {
        if (type == null) throw new IllegalArgumentException("type cannot be null");
        switch (type.toLowerCase().trim()) {
            case "light": return new Light(id);
            case "thermostat": return new Thermostat(id, 70);
            case "door": return new DoorLock(id);
            default: throw new IllegalArgumentException("Unknown device type: " + type);
        }
    }
}

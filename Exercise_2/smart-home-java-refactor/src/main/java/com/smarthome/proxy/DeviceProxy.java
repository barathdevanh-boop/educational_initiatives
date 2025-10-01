package com.smarthome.proxy;
import com.smarthome.model.SmartDevice;
import java.util.logging.Logger;
public class DeviceProxy {
    private static final Logger LOGGER = Logger.getLogger(DeviceProxy.class.getName());
    private final SmartDevice realDevice;
    private final boolean authorized;
    public DeviceProxy(SmartDevice device, boolean authorized) {
        if (device == null) throw new IllegalArgumentException("device cannot be null");
        this.realDevice = device;
        this.authorized = authorized;
    }
    private void check() {
        if (!authorized) throw new SecurityException("Access denied to device " + realDevice.getId());
    }
    public SmartDevice getRealDevice() { check(); return realDevice; }
    public String status() { check(); return realDevice.status(); }
}

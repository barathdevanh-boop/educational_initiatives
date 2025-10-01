package com.smarthome.hub;
public interface HubObserver {
    void update(String event, Object data);
}

package com.designpatterns.behavioral.observer;
import java.util.logging.Logger;
public class NewsSubscriber implements Observer {
    private static final Logger LOGGER = Logger.getLogger(NewsSubscriber.class.getName());
    private final String name;
    public NewsSubscriber(String name) { if (name == null || name.isEmpty()) throw new IllegalArgumentException("name required"); this.name = name; }
    @Override public void update(String message) { LOGGER.info(name + " received news: " + message); System.out.println(name + " -> " + message); }
}

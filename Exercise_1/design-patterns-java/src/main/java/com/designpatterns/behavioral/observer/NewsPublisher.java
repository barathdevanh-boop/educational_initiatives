package com.designpatterns.behavioral.observer;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.logging.Logger;
public class NewsPublisher implements Subject {
    private static final Logger LOGGER = Logger.getLogger(NewsPublisher.class.getName());
    private final CopyOnWriteArrayList<Observer> observers = new CopyOnWriteArrayList<>();
    private final String name;
    public NewsPublisher(String name) { if (name == null || name.isEmpty()) throw new IllegalArgumentException("name required"); this.name = name; }
    @Override public void register(Observer o) { if (o != null) observers.addIfAbsent(o); }
    @Override public void unregister(Observer o) { observers.remove(o); }
    @Override public void notifyObservers(String message) {
        LOGGER.info("Publishing message: " + message);
        for (Observer o : observers) {
            try { o.update(message); } catch (Exception ex) { LOGGER.warning("Observer failed: " + ex.getMessage()); }
        }
    }
    public void publish(String message) { notifyObservers(message); }
}

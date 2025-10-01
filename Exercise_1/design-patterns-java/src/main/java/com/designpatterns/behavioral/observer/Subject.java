package com.designpatterns.behavioral.observer;

public interface Subject {
    void register(Observer o);
    void unregister(Observer o);
    void notifyObservers(String message);
}

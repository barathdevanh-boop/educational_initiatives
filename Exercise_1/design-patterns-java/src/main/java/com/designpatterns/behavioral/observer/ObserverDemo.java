package com.designpatterns.behavioral.observer;
public class ObserverDemo {
    public static void runDemo() {
        NewsPublisher publisher = new NewsPublisher("GlobalNews");
        NewsSubscriber s1 = new NewsSubscriber("Alice");
        NewsSubscriber s2 = new NewsSubscriber("Bob");
        publisher.register(s1);
        publisher.register(s2);
        publisher.publish("Observer pattern: Breaking - Pattern demos ready.");
        publisher.unregister(s2);
        publisher.publish("Observer pattern: Only Alice should see this."); 
    }
}

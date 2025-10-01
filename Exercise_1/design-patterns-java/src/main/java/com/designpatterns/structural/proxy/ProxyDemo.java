package com.designpatterns.structural.proxy;
public class ProxyDemo {
    public static void runDemo() {
        Image img = new ImageProxy("photo1.png"); 
        System.out.println("First display (loads):"); img.display();
        System.out.println("Second display (cached):"); img.display();
    }
}

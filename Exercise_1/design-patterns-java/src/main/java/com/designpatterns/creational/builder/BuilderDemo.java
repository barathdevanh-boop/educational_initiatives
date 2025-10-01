package com.designpatterns.creational.builder;
public class BuilderDemo {
    public static void runDemo() {
        Computer gaming = new ComputerBuilder().withCpu("AMD Ryzen 9").withRam(32).withStorage(1000).withGpu(true).build();
        Computer office = new ComputerBuilder().withRam(16).withStorage(512).build();
        System.out.println(gaming);
        System.out.println(office);
    }
}

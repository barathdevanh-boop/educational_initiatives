package com.designpatterns.creational.builder;
public class Computer {
    private final String cpu;
    private final int ramGb;
    private final int storageGb;
    private final boolean hasGpu;
    public Computer(String cpu, int ramGb, int storageGb, boolean hasGpu) { this.cpu = cpu; this.ramGb = ramGb; this.storageGb = storageGb; this.hasGpu = hasGpu; }
    @Override public String toString() { return String.format("Computer[cpu=%s, ram=%dGB, storage=%dGB, gpu=%s]", cpu, ramGb, storageGb, hasGpu); }
}

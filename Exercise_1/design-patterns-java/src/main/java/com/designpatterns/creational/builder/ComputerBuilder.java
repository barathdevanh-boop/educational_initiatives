package com.designpatterns.creational.builder;
public class ComputerBuilder {
    private String cpu = "Intel i5"; private int ramGb = 8; private int storageGb = 256; private boolean hasGpu = false;
    public ComputerBuilder withCpu(String cpu) { if (cpu != null && !cpu.isEmpty()) this.cpu = cpu; return this; }
    public ComputerBuilder withRam(int gb) { if (gb > 0) this.ramGb = gb; return this; }
    public ComputerBuilder withStorage(int gb) { if (gb > 0) this.storageGb = gb; return this; }
    public ComputerBuilder withGpu(boolean v) { this.hasGpu = v; return this; }
    public Computer build() { return new Computer(cpu, ramGb, storageGb, hasGpu); }
}

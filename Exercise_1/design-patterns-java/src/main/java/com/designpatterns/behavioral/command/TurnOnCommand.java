package com.designpatterns.behavioral.command;

public class TurnOnCommand implements Command {
    private final Light light;
    public TurnOnCommand(Light light) { if (light == null) throw new IllegalArgumentException("light required"); this.light = light; }
    @Override public void execute() { light.turnOn(); }
}

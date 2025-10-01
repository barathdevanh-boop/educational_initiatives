package com.designpatterns.behavioral.command;

public class TurnOffCommand implements Command {
    private final Light light;
    public TurnOffCommand(Light light) { if (light == null) throw new IllegalArgumentException("light required"); this.light = light; }
    @Override public void execute() { light.turnOff(); }
}

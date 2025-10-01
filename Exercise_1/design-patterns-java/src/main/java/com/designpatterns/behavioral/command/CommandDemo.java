package com.designpatterns.behavioral.command;
public class CommandDemo {
    public static void runDemo() {
        Light livingRoom = new Light("LivingRoom"); 
        TurnOnCommand on = new TurnOnCommand(livingRoom);
        TurnOffCommand off = new TurnOffCommand(livingRoom);
        RemoteControlInvoker remote = new RemoteControlInvoker();
        remote.setCommand("A", on);
        remote.setCommand("B", off);
        System.out.println("Pressing A"); remote.press("A"); 
        System.out.println("Pressing B"); remote.press("B"); 
    }
}

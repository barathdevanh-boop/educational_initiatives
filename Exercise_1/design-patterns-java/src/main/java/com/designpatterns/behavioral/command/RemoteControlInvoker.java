package com.designpatterns.behavioral.command;
import java.util.HashMap;
import java.util.Map;
public class RemoteControlInvoker {
    private final Map<String, Command> slot = new HashMap<>();
    public void setCommand(String button, Command command) { slot.put(button, command); }
    public void press(String button) {
        Command c = slot.get(button);
        if (c != null) c.execute();
        else System.out.println("No command assigned to button: " + button);
    }
}

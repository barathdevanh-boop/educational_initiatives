package com.smarthome.ui;
import com.smarthome.hub.SmartHub;
import com.smarthome.factory.DeviceFactory;
import com.smarthome.hub.Schedule;
import com.smarthome.hub.Trigger;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import com.smarthome.Config;
public class UserInterface implements Runnable {
    private static final Logger LOGGER = Logger.getLogger(UserInterface.class.getName());
    private final SmartHub hub;
    private final AtomicBoolean running;
    public UserInterface(SmartHub hub, AtomicBoolean running) {
        this.hub = hub;
        this.running = running;
    }
    private void printMenu() {
        System.out.println("\n--- SmartHome Menu ---");
        System.out.println("1. Add Device (example: add light 4)");
        System.out.println("2. TurnOn <id> (example: turnOn 1)");
        System.out.println("3. TurnOff <id> (example: turnOff 1)");
        System.out.println("4. SetTemp <id> <temp> (example: setTemp 2 72)");
        System.out.println("5. Status");
        System.out.println("6. Exit");
        System.out.print("Enter command: ");
    }
    @Override
    public void run() {
        try (Scanner scanner = new Scanner(System.in)) {
            int poll = Config.getInt("app.loop.pollMillis", 200);
            while (running.get()) {
                printMenu();
                String line = null;
                if (scanner.hasNextLine()) {
                    line = scanner.nextLine().trim();
                }
                if (line == null || line.isEmpty()) {
                    try { Thread.sleep(poll); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); break; }
                    continue;
                }
                String[] parts = line.split("\\s+");
                String cmd = parts[0].toLowerCase();
                try {
                    switch (cmd) {
                        case "add":
                            if (parts.length < 3) { System.out.println("Usage: add <type> <id>"); break; }
                            String type = parts[1];
                            int id = Integer.parseInt(parts[2]);
                            hub.addDevice(DeviceFactory.createDevice(id, type), true);
                            break;
                        case "turnon":
                            if (parts.length < 2) { System.out.println("Usage: turnOn <id>"); break; }
                            hub.turnOn(Integer.parseInt(parts[1]));
                            break;
                        case "turnoff":
                            if (parts.length < 2) { System.out.println("Usage: turnOff <id>"); break; }
                            hub.turnOff(Integer.parseInt(parts[1]));
                            break;
                        case "settemp":
                            if (parts.length < 3) { System.out.println("Usage: setTemp <id> <temp>"); break; }
                            hub.setTemperature(Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
                            break;
                        case "status":
                            hub.statusReport();
                            break;
                        case "exit":
                        case "6":
                            System.out.println("Exiting...");
                            running.set(false);
                            break;
                        default:
                            System.out.println("Unknown command: " + cmd);
                    }
                } catch (NumberFormatException nfe) {
                    System.out.println("Invalid number format: " + nfe.getMessage());
                } catch (Exception ex) {
                    System.out.println("Error: " + ex.getMessage());
                }
            }
        } catch (Exception ex) {
            LOGGER.severe("UI loop terminated unexpectedly: " + ex.getMessage());
        } finally {
            LOGGER.info("UserInterface stopped");
        }
    }
}

package com.designpatterns.ui;
import com.designpatterns.behavioral.observer.ObserverDemo;
import com.designpatterns.behavioral.command.CommandDemo;
import com.designpatterns.creational.factory.FactoryDemo;
import com.designpatterns.creational.builder.BuilderDemo;
import com.designpatterns.structural.proxy.ProxyDemo;
import com.designpatterns.structural.adapter.AdapterDemo;
import com.designpatterns.common.Config;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
public class UserInterface implements Runnable {
    private static final Logger LOGGER = Logger.getLogger(UserInterface.class.getName());
    private final AtomicBoolean running;
    public UserInterface(AtomicBoolean running) { this.running = running; }
    private void printMenu() {
        System.out.println("\n=== Design Patterns Demos ===");
        System.out.println("1 - Behavioral: Observer");
        System.out.println("2 - Behavioral: Command");
        System.out.println("3 - Creational: Factory Method");
        System.out.println("4 - Creational: Builder");
        System.out.println("5 - Structural: Proxy");
        System.out.println("6 - Structural: Adapter");
        System.out.println("7 - Exit");
        System.out.print("Choose an option: ");
    }
    @Override public void run() {
        int poll = Config.getInt("app.loop.pollMillis", 200);
        try (Scanner scanner = new Scanner(System.in)) {
            while (running.get()) {
                printMenu();
                String line = null;
                if (scanner.hasNextLine()) line = scanner.nextLine().trim();
                if (line == null || line.isEmpty()) {
                    try { Thread.sleep(poll); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); break; }
                    continue;
                }
                try {
                    switch (line) {
                        case "1": ObserverDemo.runDemo(); break;
                        case "2": CommandDemo.runDemo(); break;
                        case "3": FactoryDemo.runDemo(); break;
                        case "4": BuilderDemo.runDemo(); break;
                        case "5": ProxyDemo.runDemo(); break;
                        case "6": AdapterDemo.runDemo(); break;
                        case "7": System.out.println("Exiting..."); running.set(false); break;
                        default: System.out.println("Unknown option: " + line);
                    }
                } catch (Exception ex) {
                    System.out.println("Error executing demo: " + ex.getMessage());
                }
            }
        } catch (Exception ex) {
            LOGGER.severe("UI encountered an error: " + ex.getMessage());
        } finally {
            LOGGER.info("UserInterface stopped");
        }
    }
}

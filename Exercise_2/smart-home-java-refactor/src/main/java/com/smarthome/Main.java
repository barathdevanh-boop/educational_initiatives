package com.smarthome;
import com.smarthome.factory.DeviceFactory;
import com.smarthome.hub.SmartHub;
import com.smarthome.hub.Schedule;
import com.smarthome.hub.Trigger;
import com.smarthome.ui.UserInterface;
import com.smarthome.model.SmartDevice;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    public static void main(String[] args) {
        LoggerConfig.init();
        LOGGER.info("Starting SmartHomeSystem");
        final SmartHub hub = new SmartHub();
        // create initial devices
        SmartDevice light1 = DeviceFactory.createDevice(1, "light");
        SmartDevice thermo = DeviceFactory.createDevice(2, "thermostat");
        SmartDevice door = DeviceFactory.createDevice(3, "door");
        hub.addDevice(light1, true);
        hub.addDevice(thermo, true);
        hub.addDevice(door, true);
        hub.addSchedule(new Schedule(2, "06:00", "Turn On"));
        hub.addTrigger(new Trigger("temperature > 75", "turnOff(1)"));
        // running flag and shutdown hook (no hardcoded while(true))
        final AtomicBoolean running = new AtomicBoolean(true);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            LOGGER.info("Shutdown requested. Stopping application...");
            running.set(false);
            try { TimeUnit.SECONDS.sleep(Config.getInt("app.shutdown.gracePeriodSeconds", 5)); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }));
        // start UI in its own thread
        ExecutorService uiExecutor = Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r, "ui-thread"); t.setDaemon(false); return t;
        });
        uiExecutor.submit(new UserInterface(hub, running));
        // main thread can perform background tasks such as scheduled checks (representational)
        ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleAtFixedRate(() -> {
            // lightweight periodic task
            hub.statusReport();
        }, 10, 30, TimeUnit.SECONDS);
        // wait until running becomes false
        while (running.get()) {
            try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); break; }
        }
        // shutdown executors
        uiExecutor.shutdown();
        scheduler.shutdown();
        try {
            if (!uiExecutor.awaitTermination(5, TimeUnit.SECONDS)) uiExecutor.shutdownNow();
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) scheduler.shutdownNow();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        LOGGER.info("SmartHomeSystem stopped");
    }
}

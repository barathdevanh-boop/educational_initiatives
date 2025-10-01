package com.designpatterns;
import com.designpatterns.common.LoggerConfig;
import com.designpatterns.common.Config;
import com.designpatterns.ui.UserInterface;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    public static void main(String[] args) {
        LoggerConfig.init();
        LOGGER.info("Design Patterns Demo - starting");
        final AtomicBoolean running = new AtomicBoolean(true);
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            LOGGER.info("Shutdown requested"); running.set(false);
            try { TimeUnit.SECONDS.sleep(Config.getInt("app.shutdown.gracePeriodSeconds", 3)); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        }));
        ExecutorService ui = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "ui-thread"); t.setDaemon(false); return t; });
        ui.submit(new UserInterface(running));
        try {
            while (running.get()) {
                try { Thread.sleep(500); } catch (InterruptedException ie) { Thread.currentThread().interrupt(); break; }
            }
        } finally {
            ui.shutdown();
            try {
                if (!ui.awaitTermination(5, TimeUnit.SECONDS)) ui.shutdownNow();
            } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            LOGGER.info("Design Patterns Demo - stopped");
        }
    }
}

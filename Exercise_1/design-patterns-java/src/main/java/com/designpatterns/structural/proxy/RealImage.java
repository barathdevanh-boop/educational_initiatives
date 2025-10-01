package com.designpatterns.structural.proxy;
import java.util.logging.Logger;
public class RealImage implements Image {
    private static final Logger LOGGER = Logger.getLogger(RealImage.class.getName());
    private final String filename;
    public RealImage(String filename) { if (filename == null || filename.isEmpty()) throw new IllegalArgumentException("filename required"); this.filename = filename; loadFromDisk(); }
    private void loadFromDisk() { LOGGER.info("Loading image from disk: " + filename); try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); } System.out.println("[Loaded] " + filename); }
    @Override public void display() { System.out.println("Displaying " + filename); }
}

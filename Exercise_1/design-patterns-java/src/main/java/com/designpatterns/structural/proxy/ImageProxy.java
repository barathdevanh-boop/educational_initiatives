package com.designpatterns.structural.proxy;
public class ImageProxy implements Image {
    private final String filename;
    private RealImage realImage;
    public ImageProxy(String filename) { this.filename = filename; }
    @Override public synchronized void display() { if (realImage == null) realImage = new RealImage(filename); realImage.display(); }
}

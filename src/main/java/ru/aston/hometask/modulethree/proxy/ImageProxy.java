package ru.aston.hometask.modulethree.proxy;

public class ImageProxy implements Image {

    private final String filename;
    private RealImage realImage;

    public ImageProxy(final String filename) {
        this.filename = filename;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }

        realImage.display();
    }
}

package ru.aston.hometask.modulethree.builder;

public class ComputerBuilder {

    private String processor;
    private int ram;
    private int storage;
    private String graphicsCard;

    public ComputerBuilder processor(String processor) {
        this.processor = processor;
        return this;
    }

    public ComputerBuilder ram(int ram) {
        this.ram = ram;
        return this;
    }

    public ComputerBuilder storage(int storage) {
        this.storage = storage;
        return this;
    }

    public ComputerBuilder graphicsCard(String graphicsCard) {
        this.graphicsCard = graphicsCard;
        return this;
    }

    public Computer build() {
        return new Computer(
                processor,
                ram,
                storage,
                graphicsCard
        );
    }
}

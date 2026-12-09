package ru.aston.hometask.modulethree.chain;

public abstract class Handler {

    private Handler nextHandler;

    public Handler setNext(Handler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public void handle(String request) {
        if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}

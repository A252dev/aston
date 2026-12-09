package ru.aston.hometask.moduleone;

import java.util.Objects;

public class MutableClass {

    private String name;

    public MutableClass(final String name) {
        this.name = name;
    }

    public MutableClass(final MutableClass source) {
        Objects.requireNonNull(source, "Source cannot be null");
        this.name = source.name;
    }

    public String getName() {
        return name;
    }

    public void setName(final String name) {
        this.name = name;
    }
}

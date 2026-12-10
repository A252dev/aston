package ru.aston.hometask.moduleone;

import java.util.Objects;

public final class ImmutableClass {

    private final MutableClass mutableClass;

    public ImmutableClass(MutableClass source) {
        this.mutableClass = new MutableClass(
                Objects.requireNonNull(source, "Source cannot be null")
        );
    }

    public MutableClass getMutableClass() {
        return new MutableClass(this.mutableClass);
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        final ImmutableClass that = (ImmutableClass) obj;

        return Objects.equals(
                mutableClass.getName(),
                that.mutableClass.getName()
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(mutableClass.getName());
    }

    @Override
    public String toString() {
        return "ImmutableClass{" +
                "mutableClass=" + mutableClass.getName() +
                '}';
    }
}

package ru.aston.hometask.moduleone;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ImmutableClassTest {

    @Test
    void constructorShouldCreateDefensiveCopy() {
        MutableClass original = new MutableClass("Original");

        ImmutableClass immutable = new ImmutableClass(original);

        original.setName("Changed");

        assertEquals("Original", immutable.getMutableClass().getName());
    }

    @Test
    void getterShouldReturnDefensiveCopy() {
        ImmutableClass immutable = new ImmutableClass(
                new MutableClass("Original")
        );

        MutableClass copy = immutable.getMutableClass();
        copy.setName("Changed");

        assertEquals("Original", immutable.getMutableClass().getName());
    }

    @Test
    void constructorShouldThrowExceptionWhenSourceIsNull() {
        assertThrows(
                NullPointerException.class,
                () -> new ImmutableClass(null)
        );
    }

    @Test
    void equalsShouldReturnTrueForSameObject() {
        ImmutableClass immutable = new ImmutableClass(
                new MutableClass("Test")
        );

        assertEquals(immutable, immutable);
    }

    @Test
    void equalsShouldReturnTrueForObjectsWithSameValue() {
        ImmutableClass first = new ImmutableClass(
                new MutableClass("Test")
        );
        ImmutableClass second = new ImmutableClass(
                new MutableClass("Test")
        );

        assertEquals(first, second);
    }

    @Test
    void equalsShouldReturnFalseForObjectsWithDifferentValues() {
        ImmutableClass first = new ImmutableClass(
                new MutableClass("First")
        );
        ImmutableClass second = new ImmutableClass(
                new MutableClass("Second")
        );

        assertNotEquals(first, second);
    }

    @Test
    void equalsShouldReturnFalseWhenComparedWithNull() {
        ImmutableClass immutable = new ImmutableClass(
                new MutableClass("Test")
        );

        assertNotEquals(null, immutable);
    }

    @Test
    void hashCodeShouldBeEqualForEqualObjects() {
        ImmutableClass first = new ImmutableClass(
                new MutableClass("Test")
        );
        ImmutableClass second = new ImmutableClass(
                new MutableClass("Test")
        );

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void toStringShouldContainObjectValue() {
        ImmutableClass immutable = new ImmutableClass(
                new MutableClass("Test")
        );

        assertTrue(immutable.toString().contains("Test"));
    }
}

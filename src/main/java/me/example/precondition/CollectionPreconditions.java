package me.example.precondition;

import me.example.collection.abs.Sized;

import java.util.Collection;

//todo
public final class CollectionPreconditions {

    private CollectionPreconditions() {}

    @SafeVarargs
    public static <E> E[] notEmpty(E... array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }
        return array;
    }

    public static <E> E[] sizeAtLeast(E[] array, int size) {
        if (array.length < size) {
            throw new IllegalArgumentException("Array's size cannot be smaller than " + size);
        }
        return array;
    }

    public static <C extends Collection<?>> C notEmpty(C collection) {
        if (collection.isEmpty()) {
            throw new IllegalArgumentException("Collection cannot be empty");
        }
        return collection;
    }

    public static <C extends Collection<?>> C sizeAtLeast(C collection, int size) {
        if (collection.size() < size) {
            throw new IllegalArgumentException("Collection's size cannot be smaller than " + size);
        }
        return collection;
    }

    public static <S extends Sized<?>> S notEmpty(S sized) {
        if (sized.isEmpty()) {
            throw new IllegalArgumentException("Sized cannot be empty");
        }
        return sized;
    }

    public static <S extends Sized<?>> S sizeAtLeast(S sized, int size) {
        if (sized.size() < size) {
            throw new IllegalArgumentException("Sized's size cannot be smaller than " + size);
        }
        return sized;
    }

}

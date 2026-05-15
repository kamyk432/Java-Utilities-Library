package me.example.collection.abs;


import me.example.iterator.SingleIterator;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.function.IntFunction;

public interface Sized<E> extends Iterable<E> {

    int size();

    default boolean isEmpty() {
        return size() <= 0;
    }

    boolean contains(Object object);

    default boolean containsAll(Collection<?> collection) {
        for (Object object : collection) {
            if (!contains(object)) {
                return false;
            }
        }
        return true;
    }

    default Object[] toArray() {
        Object[] objects = new Object[size()];
        int index = 0;
        for (E element : this) {
            objects[index++] = element;
        }
        return objects;
    }

    @SuppressWarnings("unchecked")
    default <T> T[] toArray(T[] array) {
        int size = size();


        if (array.length < size) {
            array = (T[]) Array.newInstance(array.getClass().getComponentType(), size);
        }

        int index = 0;
        for (E element : this) {
            array[index++] = (T) element;
        }

        if (size < array.length) {
            array[size] = null;
        }

        return array;
    }

    default <T> T[] toArray(IntFunction<T[]> generator) {
        return toArray(generator.apply(0));
    }

    @SafeVarargs
    static <E> Sized<E> ofArray(E... array) {
        return ofCollection(Arrays.asList(array));
    }

    static <E> Sized<E> ofSingle(E single) {
        return new Sized<>() {
            @Override
            public int size() {
                return 1;
            }

            @Override
            public boolean contains(Object object) {
                return Objects.equals(single, object);
            }

            @Override
            public Iterator<E> iterator() {
                return SingleIterator.of(single);
            }
        };
    }

    static <E> Sized<E> ofCollection(Collection<E> collection) {
        return new Sized<>() {

            @Override
            public int size() {
                return collection.size();
            }

            @SuppressWarnings("SuspiciousMethodCalls")
            @Override
            public boolean contains(Object object) {
                return collection.contains(object);
            }

            @Override
            public Iterator<E> iterator() {
                return collection.iterator();
            }
        };
    }
}

package me.example.collection.abs;

import java.util.Collection;
import java.util.function.IntFunction;
//unsure make this an abs class for final methods
public interface UnmodifiableCollection<E> extends Collection<E>, Sized<E> {

    @Override
    default boolean containsAll(Collection<?> collection) {
        return Sized.super.containsAll(collection);
    }

    @Override
    default boolean isEmpty() {
        return Sized.super.isEmpty();
    }

    @Override
    default Object[] toArray() {
        return Sized.super.toArray();
    }

    @Override
    default <T> T[] toArray(T[] array) {
        return Sized.super.toArray(array);
    }

    @Override
    default <T> T[] toArray(IntFunction<T[]> generator) {
        return Sized.super.toArray(generator);
    }

    @Override
    default boolean add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override
    default boolean remove(Object o) {
        throw new UnsupportedOperationException();
    }


    @Override
    default boolean addAll(Collection<? extends E> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    default boolean removeAll(Collection<?> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    default boolean retainAll(Collection<?> c) {
        throw new UnsupportedOperationException();
    }

    @Override
    default void clear() {
        throw new UnsupportedOperationException();
    }
}

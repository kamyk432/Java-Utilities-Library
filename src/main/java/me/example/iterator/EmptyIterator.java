package me.example.iterator;

import me.example.optional.Nullable;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

public final class EmptyIterator<E> implements Iterator<E> {

    private static final EmptyIterator<?> INSTANCE = new EmptyIterator<>();

    private EmptyIterator() {}

    @SuppressWarnings("unchecked")
    public static <E> EmptyIterator<E> getInstance() {
        return (EmptyIterator<E>) INSTANCE;
    }

    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public E next() {
        throw new NoSuchElementException();
    }

    @Override
    public void forEachRemaining(Consumer<? super E> action) {
        Nullable.notNull(action);
    }
}

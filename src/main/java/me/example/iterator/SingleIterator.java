package me.example.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class SingleIterator<E> implements Iterator<E> {

    private final E element;
    private boolean visited;

    public SingleIterator(E element) {
        this.element = element;
        this.visited = false;
    }

    public static <E> SingleIterator<E> of(E element) {
        return new SingleIterator<>(element);
    }

    @Override
    public boolean hasNext() {
        return !visited;
    }

    @Override
    public E next() {
        if (visited) {
            throw new NoSuchElementException();
        }
        visited = true;
        return element;
    }
}

package me.example.iterator;

import java.util.*;
import java.util.function.Consumer;

public class RandomIterator<E> implements Iterator<E> {

    private final Collection<E> original;
    private final Random random;
    private final List<E> internalList;
    private int cursor;

    public RandomIterator(Set<E> set, Random random) {
        this(random, set);
    }

    public RandomIterator(List<E> list, Random random) {
        this(random, list);
    }

    private RandomIterator(Random random, Collection<E> collection) { // reversed inner constructor arguments order for no ambiguity
        this.internalList = new ArrayList<>(collection);
        this.random = random;
        this.cursor = -1;
        this.original = collection;
    }


    @Override
    public boolean hasNext() {
        return internalList.size() > 1;
    }

    @Override
    public E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        if (cursor != -1) {
            internalList.remove(cursor);
        }
        cursor = random.nextInt(internalList.size());
        return internalList.get(cursor);
    }

    @Override
    public void remove() {
        if (cursor == -1) {
            throw new IllegalStateException();//todo mesdsage
        }
        switch (original) {
            case List<E> list -> {
                list.remove(cursor);
            }
            case Set<E> set -> set.remove(internalList.get(cursor));
            default -> {
            }
        }
    }

    @Override
    public void forEachRemaining(Consumer<? super E> action) {
        Iterator.super.forEachRemaining(action);//todo
    }
}
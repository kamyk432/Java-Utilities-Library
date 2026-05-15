package me.example.iterator;

import java.util.*;

public class RandomListIterator<E> implements Iterator<E> {

    private final Random random;
    private final List<E> list;
    private final List<Integer> accesses;

    private int access;
    private int cursor;

    public RandomListIterator(List<E> list, Random random) {
        this.list = list;
        this.random = random;
        this.cursor = -1;
        this.access = -1;

        this.accesses = new ArrayList<>();
        for (int i = 0; i< this.list.size(); i++) {
            accesses.add(i);
        }
    }

    @Override
    public boolean hasNext() {
        return !accesses.isEmpty();
    }

    @Override
    public E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        // pointing at a new access
        cursor = random.nextInt(accesses.size());
        // retrieving the access
        access = accesses.remove(cursor);
        // returning the corresponding element of the actual list
        return list.get(access);
    }

    @Override
    public void remove() {
        if (cursor == -1) { // currently pointing at no element. either because next() was never called,
            // or remove() was called twice without a next() between
            throw new IllegalStateException();
        }
        // removing corresponding element in the actual list
        list.remove(access);

        // decrementing all accesses which are past the access we removed
        // due to elements in original list changing their indexes
        for (int i = 0; i < accesses.size(); i++) {
            if (accesses.get(i) > access) {
                accesses.set(i, accesses.get(i) - 1);
            }
        }// unsure
//        for (int i = cursor; i < accesses.size(); i++) {
//            accesses.set(i, accesses.get(i)-1);
//        }
        // after removal, pointing at no element
        cursor = -1;
        access = -1;
    }
}

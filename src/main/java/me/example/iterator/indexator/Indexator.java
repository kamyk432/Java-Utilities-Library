package me.example.iterator.indexator;

import me.example.optional.Nullable;
import me.example.precondition.CollectionPreconditions;
import me.example.precondition.NumberPreconditions;

import java.util.Iterator;
import java.util.List;
/** //docs
 * Indexator an iterator used to iterate through possible elements by indexes
 * of a Finite Collection ({@link me.kamyk441.library.core.collection.abs.Sized})
 * infinitely
 * All of them can have an ascending and descending mode,
 * which will not affect RANDOM at all
 * calling this.next() will result in current index change,
 * based on the current mode
*/
public class Indexator<E> implements Iterator<E> {

    private final E[] elements;
    private final int length;
    private int index;
    private IndexatorFunction function;

    @SafeVarargs
    public Indexator(E... elements) {
        // final fields
        this.elements = CollectionPreconditions.notEmpty(elements);
        this.length = elements.length;

        // default fields, changeable through methods
        this.index = 0;
        this.function = IndexatorFunction.normal();
    }

    @SuppressWarnings("unchecked")
    public Indexator(int length) {
        this((E[]) new Object[NumberPreconditions.positive(length)]);
    }

    @SuppressWarnings("unchecked")
    public Indexator(List<E> elements) {
        this((E[]) elements.toArray());
    }

    public boolean isIndex(int index) {
        return 0 <= index && index < this.length;
    }

    private void validateIndex(int index) {
        if (!isIndex(index)) {
            throw new ArrayIndexOutOfBoundsException("Invalid index " + index + " for array of length " + length);
        }
    }

    public Indexator<E> setIndex(int index) {
        this.validateIndex(index);
        this.index = index;
        return this;
    }

    public Indexator<E> setFunction(IndexatorFunction function) {
        this.function = Nullable.notNull(function);
        return this;
    }

    public int getIndex() {
        return index;
    }

    public boolean isAtBottom() {
        return index == 0;
    }

    public boolean isAtPeak() {
        return index == length - 1;
    }

    public int length() {
        return length;
    }

    public E get(int index) {
        this.validateIndex(index);
        return elements[index];
    }

    public E current() {
        return get(index);
    }

    @Override
    public E next() {
        this.index = function.next(index, length);
        return current();
    }

    @Override
    public boolean hasNext() {
        return true;
    }
}

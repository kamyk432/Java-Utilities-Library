package me.example.collection;

import me.example.collection.abs.Sized;
import me.example.collection.abs.UnmodifiableCollection;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Union<E> implements UnmodifiableCollection<E> {

    private final Sized<? extends E> sized1;
    private final Sized<? extends E> sized2;

    public Union(Sized<? extends E> sized1, Sized<? extends E> sized2) {
        this.sized1 = sized1;
        this.sized2 = sized2;
    }

    // THESE STATIC HELPER METHODS MIGHT SEEM BOILERPLATE AND UNSCALABLE, BUT
    // THEY ARE NOT REQUIRED TO BE USED, THEY ONLY *ADD* COMFORTABILITY,
    // THEY DO NOT COMPLICATE ANYTHING, THEY ARE OPTIONAL TO USE

    // collection, collection
    public static <E> Union<E> of(Collection<? extends E> collection1, Collection<? extends E> collection2) {
        return new Union<>(Sized.ofCollection(collection1), Sized.ofCollection(collection2));
    }

    // collection, single
    public static <E> Union<E> of(Collection<? extends E> collection, E single) {
        return new Union<>(Sized.ofCollection(collection), Sized.ofSingle(single));
    }

    // collection, array
    @SafeVarargs
    public static <E> Union<E> of(Collection<? extends E> collection, E... array) {
        return new Union<>(Sized.ofCollection(collection), Sized.ofArray(array));
    }

    // single, array
    @SafeVarargs
    public static <E> Union<E> of(E single, E... array) {
        return new Union<>(Sized.ofSingle(single), Sized.ofArray(array));
    }

    // single, single
    public static <E> Union<E> of(E single1, E single2) {
        return new Union<>(Sized.ofSingle(single1), Sized.ofSingle(single2));
    }

    // unite
    public Union<E> unite(Sized<? extends E> sized) {
        return new Union<>(this, sized);
    }

    // unite with collection
    public Union<E> unite(Collection<? extends E> collection) {
        return this.unite(Sized.ofCollection(collection));
    }

    // unite with array
    @SafeVarargs
    public final Union<E> unite(E... array) {
        return this.unite(Sized.ofArray(array));
    }

    // unite with single
    public Union<E> unite(E single) {
        return this.unite(Sized.ofSingle(single));
    }

    @Override
    public int size() {
        return sized1.size() + sized2.size();
    }

    @Override
    public boolean contains(Object o) {
        return sized1.contains(o) || sized2.contains(o);
    }

    @Override
    public Iterator<E> iterator() {
        return new UnionIterator();
    }

    private final class UnionIterator implements Iterator<E> {

        private boolean first;
        private final Iterator<? extends E> firstIterator;
        private final Iterator<? extends E> secondIterator;

        public UnionIterator() {
            this.first = true;
            this.firstIterator = sized1.iterator();
            this.secondIterator = sized2.iterator();
        }

        //todo: check
        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }

            if (first) {
                if (!firstIterator.hasNext()) {
                    first = false;
                    return next();
                }
                return firstIterator.next();
            } else {
                return secondIterator.next();
            }
        }

        @Override
        public boolean hasNext() {
            return firstIterator.hasNext() || secondIterator.hasNext();
        }

        @Override
        public void remove() {
            if (first) {
                firstIterator.remove();
            } else {
                secondIterator.remove();
            }
        }
    }
}

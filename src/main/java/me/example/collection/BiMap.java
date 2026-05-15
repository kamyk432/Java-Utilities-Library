package me.example.collection;

import me.example.optional.Nullable;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BiMap<A, B> {

    private final HashMap<A, B> forward = new HashMap<>();
    private final HashMap<B, A> inverse = new HashMap<>();

    public int size() {
        return forward.size();
    }

    public boolean isEmpty() {
        return forward.isEmpty();
    }

    public boolean containsA(A a) {
        return forward.containsKey(a);
    }

    public boolean containsB(B b) {
        return inverse.containsKey(b);
    }

    public A getA(B b) {
        return inverse.get(b);
    }

    public B getB(A a) {
        return forward.get(a);
    }

    public A getOrADefault(B b, A def) {
        A a = inverse.get(b);
        return a == null ? def : a;
    }

    public B getBOrDefault(A a, B def) {
        B b = forward.get(a);
        return b == null ? def : b;
    }

    /**
     * @return {@code true} if the map did not already contain A nor B
     * {@code false} if the map already contained A or B, which means some
     * values got replaced
     */
    public boolean put(A a, B b) {
        Nullable.notNullAs(a, "A");
        Nullable.notNullAs(b, "B");//todo replace NPE's everywhere in this class
        B replacedB = this.removeByA(a);
        A replacedA = this.removeByB(b);
        forward.put(a, b);
        inverse.put(b, a);
        return replacedA == null && replacedB == null;
    }

    public B removeByA(A a) {
        if (a == null) {
            throw new NullPointerException("a cannot be null");
        }
        // getting the B that currently corresponds to
        // the argument A, while removing it
        B b = forward.remove(a);
        if (b  == null) {
            // the A doesn't have any corresponding B,
            // meaning it doesn't exist in forward and should
            // NOT exist in inverse unless the maps become unsynchronized by a bug
            return null;
        }
        inverse.remove(b);
        return b;
    }

    public A removeByB(B b) {
        if (b == null) {
            throw new NullPointerException("b cannot be null");
        }
        // getting the A that currently corresponds to
        // the argument B, while removing it
        A a = inverse.remove(b);
        if (a == null) {
            // the B doesn't have any corresponding A,
            // meaning it doesn't exist in inverse and should
            // NOT exist in forward unless the maps become unsynchronized by a bug
            return null;
        }
        forward.remove(a);
        return a;
    }

    public BiMap<A, B> putAll(BiMap<? extends A, ? extends B> biMap) {
        for (Pair<? extends A, ? extends B> pair : biMap.pairs()) {
            this.put(pair.getA(), pair.getB());
        }
        return this;
    }

    public BiMap<A, B> clear() {
        forward.clear();
        inverse.clear();
        return this;
    }

    public Set<A> setOfA() {
        return forward.keySet();
    }

    public Set<B> setOfB() {
        return inverse.keySet();
    }

    // these methods exposed mutable entries which could broke the bimap by editing only
    // one of the 2 HashMap instances
    // the "pairs" ones are inefficient though. they take o(1) to create and then o(1) to iterate
//    public Set<Entry<A, B>> entrySet() {
//        return forward.entrySet();
//    }
//
//    public Set<Entry<B, A>> entrySetInverted() {
//        return backward.entrySet();
//    }

    public Set<Pair<A, B>> pairs() {
        Set<Pair<A, B>> pairs = new HashSet<>();
        for (Map.Entry<A, B> entry : forward.entrySet()) {
            pairs.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
        return pairs;
    }

    public Set<Pair<B, A>> pairsInverted() {
        Set<Pair<B, A>> pairs = new HashSet<>();
        for (Map.Entry<B, A> entry : inverse.entrySet()) {
            pairs.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
        return pairs;
    }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<A, B> entry : forward.entrySet()) {
            if (!first) {
                string.append(", ");
            }
            string.append("{a=");
            string.append(entry.getKey());
            string.append(", b=");
            string.append(entry.getValue());
            string.append("}");
            first = false;
        }
        string.append("}");
        return string.toString();
    }
}

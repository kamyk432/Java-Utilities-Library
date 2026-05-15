package me.example.collection;

import java.util.Objects;

public class Pair<A, B> {

    private final A a;
    private final B b;

    public Pair(A a, B b) {
        this.a = a;
        this.b = b;
    }

    public A getA() {
        return a;
    }

    public B getB() {
        return b;
    }

    @Override
    public String toString() {
        return "{" + "a=" + a + ", b=" + b + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Pair<?, ?> that)) {
            return false;
        }
        return Objects.equals(a, that.a) && Objects.equals(b, that.b);
    }
}

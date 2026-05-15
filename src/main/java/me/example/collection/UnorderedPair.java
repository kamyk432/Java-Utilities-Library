package me.example.collection;

import java.util.Objects;


// unused -> remove?
public class UnorderedPair<A, B> {

    private final A a;
    private final B b;

    public UnorderedPair(A a, B b) {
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
    public boolean equals(Object object) {
        if (!(object instanceof UnorderedPair<?, ?>)) {
            return false;
        }
        UnorderedPair<?, ?> that = (UnorderedPair<?, ?>) object;
        return Objects.equals(this.a, that.a) && Objects.equals(this.b, that.b) ||
            Objects.equals(this.a, that.b) && Objects.equals(this.b, this.a);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(a) ^ Objects.hashCode(b);
    }

}

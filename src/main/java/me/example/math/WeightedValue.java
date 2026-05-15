package me.example.math;

public record WeightedValue<V> (V value, int weight) {

    public WeightedValue {
        if (weight < 0) {//todo precons
            throw new IllegalArgumentException("Weight cannot be negative");
        }
    }

    public WeightedValue(V value) {
        this(value, 1);
    }
}

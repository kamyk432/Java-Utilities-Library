package me.example.math.random;

import me.example.optional.Optional;

import java.util.Random;

public record ChancedValue<V> (
        V value,
        double chance
) {

    public ChancedValue(V value, double chance) {
        this.value = value;
        this.chance = Math.min(1, Math.max(0, chance));
    }


    public Optional<V> roll(Random random) {
        return Randoms.roll(random, chance) ? Optional.present(value) : Optional.absent();
    }
}

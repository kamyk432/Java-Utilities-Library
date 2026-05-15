package me.example.math.random;

import me.example.collection.abs.Sized;
import me.example.exception.runtime.UnreachableCodeException;
import me.example.math.WeightedValue;
import me.example.optional.Optional;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Random;

public class Randoms {

    public static boolean roll(Random random, double precentage) {
        return random.nextDouble() < precentage;
    }

    public static <T> Optional<T> weightedRandom(Random random, Collection<WeightedValue<? extends T>> weightedValues) {
        if (weightedValues.isEmpty()) { //todo precons
            throw new IllegalArgumentException("elements");
        }
        int totalWeight = 0;

        for (WeightedValue<? extends T> weightedValue : weightedValues) {
            totalWeight += weightedValue.weight();
        }

        if (totalWeight == 0) { // no element has positive weight
            return Optional.absent();
        }

        int picked = random.nextInt(totalWeight);
        for (WeightedValue<? extends T> weightedValue : weightedValues) {
            picked -= weightedValue.weight();
            if (picked < 0) {
                return Optional.present(weightedValue.value());
            }
        }
        throw new UnreachableCodeException();
    }

    public static <T> Optional<T> randomFromList(Random random, List<T> list) {
        if (list.isEmpty()) {
            return Optional.absent();
        }
        T picked = list.get(random.nextInt(list.size()));
        return Optional.present(picked);
    }

    public static <T> Optional<T> randomFromSized(Random random, Sized<? extends T> sized) {
        int size = sized.size();
        if (size == 0) {
            return Optional.absent();
        }
        int index = random.nextInt(size);
        int current = 0;

        for (T value : sized) {
            if (current++ >= index) {
                return Optional.present(value);
            }
        }
        throw new UnreachableCodeException();
    }

    public static <T> Optional<T> randomFromCollection(Random random, Collection<? extends T> collection) {
        return randomFromSized(random, Sized.ofCollection(collection));
    }

    public static <K, V> Optional<Entry<K, V>> randomFromMap(Random random, Map<K, V> map) {
        return randomFromCollection(random, map.entrySet());
    }

}

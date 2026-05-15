package me.example.yaml.value.type;

import me.example.optional.Optional;
import me.example.yaml.exception.YamlMissingKeyException;
import me.example.yaml.exception.YamlNullException;
import me.example.yaml.value.abs.YamlSequencedCollection;
import me.example.yaml.value.abs.YamlValue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class YamlMapping extends YamlSequencedCollection<YamlTuple> {

    public YamlMapping(List<YamlTuple> tuples) {
        super(tuples);
    }

    public YamlMapping(YamlTuple... tuples) {
        super(tuples);
    }

    public static YamlMapping of(List<YamlTuple> tuples) {
        return new YamlMapping(tuples);
    }

    public static YamlMapping of(YamlTuple... tuples) {
        return new YamlMapping(Arrays.asList(tuples));
    }

    public static YamlMapping of(YamlValue key, YamlValue value) {
        return of(new YamlTuple(key, value));
    }

    public static YamlMapping of(YamlValue key1, YamlValue value1, YamlValue key2, YamlValue value2) {
        return of(
                new YamlTuple(key1, value1),
                new YamlTuple(key2, value2));
    }

    public static YamlMapping of(YamlValue key1, YamlValue value1, YamlValue key2, YamlValue value2, YamlValue key3, YamlValue value3) {
        return of(
                new YamlTuple(key1, value1),
                new YamlTuple(key2, value2),
                new YamlTuple(key3, value3));
    }

    @Override
    public String toString() {
        return "YamlMapping{" + elements + '}';
    }

    public YamlValue getFirstNotNull(YamlValue key) {
        return getFirst(key).getOrThrowLazy(()->new YamlNullException(key));
    }

    public YamlValue getFirstOrThrow(YamlValue key) {
        return getFirst(key).getOrThrow(new YamlMissingKeyException(key));
    }

    public Optional<YamlValue> getFirst(YamlValue key) {
        for (YamlTuple yamlTuple : elements) {
            if (yamlTuple.getKey().equals(key)) {
                return Optional.present(yamlTuple.getValue());
            }
        }
        return Optional.absent();
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final List<YamlTuple> tuples;

        private Builder() {
            tuples = new ArrayList<>();
        }

        public Builder add(YamlValue key, YamlValue value) {
            tuples.add(new YamlTuple(key, value));
            return this;
        }

        public Builder add(YamlTuple tuple) {
            tuples.add(tuple);
            return this;

        }

        public boolean isEmpty() {
            return tuples.isEmpty();
        }

        public YamlMapping build() {
            return new YamlMapping(tuples);
        }
    }
}
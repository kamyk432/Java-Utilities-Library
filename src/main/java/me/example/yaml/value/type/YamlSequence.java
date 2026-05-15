package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlSequencedCollection;
import me.example.yaml.value.abs.YamlValue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class YamlSequence extends YamlSequencedCollection<YamlValue> {

    public YamlSequence(List<? extends YamlValue> elements) {
        super(elements);
    }

    public static YamlSequence of(List<? extends YamlValue> elements) {
        return new YamlSequence(elements);
    }

    public static YamlSequence of(YamlValue... elements) {
        return new YamlSequence(Arrays.asList(elements));
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "YamlSequence" + elements;
    }

    public static class Builder {

        private final List<YamlValue> elements;

        public Builder() {
            elements = new ArrayList<>();
        }

        public void add(YamlValue element) {
            elements.add(element);
        }

        public YamlSequence build() {
            return new YamlSequence(this.elements);
        }
    }
}

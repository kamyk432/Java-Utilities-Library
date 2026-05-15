package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlValue;

import java.util.Objects;

/**
 * This class is NOT a YamlValue
 * It is a helper record-like class
 */
public final class YamlTuple {

    private final YamlValue key;
    private final YamlValue value;

    public YamlTuple(YamlValue key, YamlValue value) {
        this.key = key;
        this.value = value;
    }

    public static YamlTuple of(YamlValue key, YamlValue value) {
        return new YamlTuple(key, value);
    }

    public YamlValue getKey() {
        return key;
    }

    public YamlValue getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "YamlTuple(" + key + ":" + value + ')';
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof YamlTuple that)) return false;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}

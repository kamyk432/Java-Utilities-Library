package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlScalar;

public final class YamlBoolean extends YamlScalar {

    public static final YamlBoolean TRUE = new YamlBoolean(true);
    public static final YamlBoolean FALSE = new YamlBoolean(false);
    private final boolean value;

    private YamlBoolean(boolean value) {
        this.value = value;
    }

    public static YamlBoolean of(boolean value) {
        return value ? TRUE : FALSE;
    }

    public boolean getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        return this == o;
    }

    @Override
    public int hashCode() {
        return value ? 1 : 0;
    }

    @Override
    public String toString() {
        return "YamlBoolean(" + value + ')';
    }
}

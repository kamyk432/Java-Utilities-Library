package me.example.yaml.value.type;

import me.example.optional.Nullable;
import me.example.yaml.value.abs.YamlScalar;

public final class YamlString extends YamlScalar {

    private final String value;

    public YamlString(String value) {
        this.value = Nullable.notNull(value);
    }

    public String getValue() {
        return value;
    }

    public static YamlString of(String string) {
        return new YamlString(string);
    }

    @Override
    public String toString() {
        return "YamlString(\"" + value + "\")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof YamlString that)) return false;
        return value.equals(that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

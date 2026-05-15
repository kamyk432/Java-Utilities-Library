package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlNumber;

import java.math.BigInteger;
import java.util.Objects;

public final class YamlInteger extends YamlNumber {

    private YamlInteger(Number value) {
        super(value);
    }

    public static YamlInteger of(Integer value) {
        return new YamlInteger(value);
    }

    public static YamlInteger of(Long value) {
        return new YamlInteger(value);
    }

    public static YamlInteger of(Byte value) {
        return new YamlInteger(value);
    }

    public static YamlInteger of(Short value) {
        return new YamlInteger(value);
    }

    public static YamlInteger of(BigInteger value) {
        return new YamlInteger(value);
    }

    @Override
    public String toString() {
        return "YamlInteger(" + value + ')';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof YamlInteger that)) return false;
        return Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }
}

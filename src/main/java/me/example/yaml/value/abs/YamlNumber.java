package me.example.yaml.value.abs;

import me.example.optional.Nullable;

public abstract class YamlNumber extends YamlScalar {

    protected final Number value;

    public YamlNumber(Number value) {
        this.value = Nullable.notNull(value);
    }

    public Number getValue() {
        return value;
    }

    public int intValue() {
        return value.intValue();
    }

    public long longValue() {
        return value.longValue();
    }

    public float floatValue() {
        return value.floatValue();
    }

    public double doubleValue() {
        return value.doubleValue();
    }

    public byte byteValue() {
        return value.byteValue();
    }

    public short shortValue() {
        return value.shortValue();
    }


}

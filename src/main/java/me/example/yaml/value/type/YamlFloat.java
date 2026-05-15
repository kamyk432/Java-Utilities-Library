package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlNumber;

import java.math.BigDecimal;
import java.util.Objects;

public final class YamlFloat extends YamlNumber {

    public YamlFloat(Double value) {
        super(value);
    }

    public YamlFloat(Float value) {
        super(value);
    }

    public YamlFloat(BigDecimal value) {
        super(value);
    }

    public static YamlFloat of(Double value) {
        return new YamlFloat(value);
    }

    public static YamlFloat of(Float value) {
        return new YamlFloat(value);
    }

    public static YamlFloat of(BigDecimal value) {
        return new YamlFloat(value);
    }

    @Override
    public String toString() {
        return "YamlFloat(" + value + ')';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof YamlFloat that)) return false;
        return Objects.equals(this.value, that.value);
    }

    @Override
    public int hashCode() {
        return value.hashCode();
    }

}

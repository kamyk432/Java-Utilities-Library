package me.example.yaml.value.type;

import me.example.yaml.value.abs.YamlScalar;

public final class YamlNull extends YamlScalar {

    public final static YamlNull NULL = new YamlNull();

    private YamlNull(){}

    public static YamlNull of() {
        return NULL;
    }

    @Override
    public String toString() {
        return "YamlNull";
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj;
    }
}

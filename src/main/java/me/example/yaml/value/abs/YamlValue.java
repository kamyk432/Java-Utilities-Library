package me.example.yaml.value.abs;

public abstract class YamlValue {

    @Override
    public abstract int hashCode();

    @Override
    public abstract boolean equals(Object obj);

    @Override
    public abstract String toString();

    public String toStringSimplified() {
        return null;//todo
    }
}
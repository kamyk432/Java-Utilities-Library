package me.example.yaml.value.abs;

import me.example.optional.Nullable;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Spliterator;
import java.util.function.Consumer;

public abstract class YamlSequencedCollection<T> extends YamlValue implements Iterable<T> {

    protected final List<T> elements;

    public YamlSequencedCollection(List<? extends T> elements) {
        this.elements = List.copyOf(Nullable.notNull(elements));
    }

    @SafeVarargs
    public YamlSequencedCollection(T... elements) {
        this.elements = List.copyOf(List.of(Nullable.notNull(elements)));
    }

    public final List<T> getElements() {
        return elements;
    }

    public final boolean isEmpty() {
        return this.elements.isEmpty();
    }

    @Override
    public final @NotNull Iterator<T> iterator() {
        return elements.iterator();
    }

    @Override
    public final void forEach(Consumer<? super T> action) {
        elements.forEach(action);
    }

    @Override
    public final Spliterator<T> spliterator() {
        return elements.spliterator();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof YamlSequencedCollection<?> that)) return false;
        return Objects.equals(elements, that.elements);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(elements);
    }
}

package me.example.optional;

import me.example.collection.abs.Sized;
import me.example.iterator.EmptyIterator;
import me.example.iterator.SingleIterator;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//todo
 // moze dac opcje zamiast jednynie Optional.present lub absent. to dac Optional.if. czy cos takiego i to by sprawdzało, proboalo by w jakis sposob wziac dane i by zwracalo po prostu optionala ktory jest pre/ab sent
public class Optional<T> implements Sized<T> {

    private static final int ABSENT_HASH = 1_949_487_031;
    private static final Optional<Object> ABSENT = new Optional<>(null, false);

    private final T value;
    private final boolean present;

    private Optional(T value, boolean present) {
        this.value = value;
        this.present = present;
    }

    public static <T> Optional<T> present(T value) {
        return new Optional<>(value, true);
    }

    @SuppressWarnings("unchecked")
    public static <T> Optional<T> absent() {
        return (Optional<T>) ABSENT;
    }

    public static <T> Optional<T> when(T value, boolean when) {
        if (when) {
            return Optional.present(value);
        } else {
            return Optional.absent();
        }
    }

    public static <T> Optional<T> when(T value, Predicate<T> when) {
        if (when.test(value)) {
            return Optional.present(value);
        } else {
            return Optional.absent();
        }
    }

    public <U> Optional<U> map(Function<? super T, ? extends U> mappingFunction) {
        return present ? Optional.present(mappingFunction.apply(value)) : absent();
    }

    @Override
    public boolean contains(Object object) {
        return present && Objects.equals(this.value, object);
    }

    @Override
    public Object[] toArray() {
        return present ? new Object[]{value} : new Object[]{} ;
    }

    @Override
    public int size() {
        return present ? 1 : 0;
    }

    public boolean isPresent() {
        return present;
    }

    public boolean isAbsent() {return !present;}

    @Override
    public boolean isEmpty() {
        return isAbsent();
    }


    public Optional<T> ifPresent(Consumer<? super T> function) {
        if (present) {
            function.accept(value);
        }
        return this;
    }
    public Optional<T> ifPresentNotNull(Consumer<? super T> function) {
        if (present && value != null) {
            function.accept(value);
        }
        return this;
    }

    public Optional<T> ifPresentOrElse(Consumer<? super T> ifPresent, Runnable orElse) {
        if (present) {
            ifPresent.accept(value);
        } else {
            orElse.run();
        }
        return this;
    }

    public Optional<T> ifAbsent(Runnable function) {
        if (!present) {
            function.run();
        }
        return this;
    }

    public Optional<T> ifAbsentOrNull(Runnable function) {
        if (!present || value == null) {
            function.run();
        }
        return this;
    }

    public T getOr(T or) {
        return present ? value : or;
    }

    public T getOrLazy(Supplier<T> or) {
        return present ? value : or.get();
    }

    public T getOrThrow() {
        if (!present) {
            throw new NoSuchElementException("Cannot retrieve optional's value; Optional's value is absent");
        }
        return value;
    }

    public <E extends Throwable> T getOrThrow(E throwable) throws E {
        if (!present) {
            throw throwable;
        }
        return value;
    }

    public <E extends Throwable> T getOrThrowLazy(Supplier<? extends E> throwable) throws E {
        if (!present) {
            throw throwable.get();
        }
        return value;
    }

    @Override
    public String toString() {
        if (present) {
            return "Optional("+value.toString()+")";
        }
        return "Optional(absent)";
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Optional<?> that)) return false;
        if (this.present && that.present) {
            return Objects.equals(this.value, that.value);
        }
        return this.present == that.present;
    }

    @Override
    public int hashCode() {
        return present ? Objects.hash(value) : ABSENT_HASH;
    }

    @Override
    public @NotNull Iterator<T> iterator() {
        if (present) {
            return new SingleIterator<>(value);
        } else {
            return EmptyIterator.getInstance();
        }
    }

    @Override
    public void forEach(Consumer<? super T> action) {
        this.ifPresent(action);
    }
}

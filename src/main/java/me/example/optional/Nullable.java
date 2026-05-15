package me.example.optional;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class Nullable<N> {

    private final N nullable;

    private static final Nullable<?> NULL = new Nullable<>(null);
    private static final int NULL_HASH = 2_108_419_042;


    private Nullable(N nullable) {
        this.nullable = nullable;
    }

    // static constructors
    @SuppressWarnings("unchecked")
    public static <N> Nullable<N> ofNull() {
        return (Nullable<N>) NULL;
    }

    public static <N> Nullable<N> ofNullable(N nullable) {
        return nullable == null ? ofNull() : ofNotNull(nullable);
    }

    public static <N> Nullable<N> ofNotNull(N notNull) {
        return new Nullable<>(Nullable.notNull(notNull));
    }

    public static <N> Nullable<N> ofNotNullAs(N notNull, String as) {
        return new Nullable<>(Nullable.notNullAs(notNull, as));
    }

    public static <N, T extends Throwable> Nullable<N> ofNotNull(N notNull, T throwable) throws T {
        return new Nullable<>(Nullable.notNull(notNull, throwable));
    }

    public static <N, T extends Throwable> Nullable<N> ofNotNullLazy(N notNull, Supplier<T> throwable) throws T {
        return new Nullable<>(Nullable.notNullLazy(notNull, throwable));
    }


    // instance methods
    public boolean isNull() {
        return Nullable.isNull(nullable);
    }

    // 6 getter methods
    public N getNotNullOr(N or) {
        return Nullable.notNullOr(this.nullable, or);
    }

    public N getNotNullOrLazy(Supplier<N> or) {
        return Nullable.notNullOrLazy(this.nullable, or);
    }

    public N getNotNull() {
        return Nullable.notNull(this.nullable);
    }

    public N getNotNullAs(String as) {
        return Nullable.notNullAs(this.nullable, as);
    }

    public <T extends Throwable> N getNotNull(T throwable) throws T {
        return Nullable.notNull(this.nullable, throwable);
    }

    public <T extends Throwable> N getNotNullLazy(Supplier<T> throwable) throws T {
        return Nullable.notNullLazy(this.nullable, throwable);
    }

    // 6 chaining methods

    public Nullable<N> notNull() {
        Nullable.notNull(nullable);
        return this;
    }

    public Nullable<N> notNullAs(String as) {
        Nullable.notNullAs(nullable, as);
        return this;
    }

    public <T extends Throwable> Nullable<N> notNull(T throwable) throws T {
        Nullable.notNull(nullable, throwable);
        return this;
    }

    public <T extends Throwable> Nullable<N> notNullLazy(Supplier<T> supplier) throws T {
        Nullable.notNullLazy(nullable, supplier);
        return this;
    }

    public Nullable<N> notNullOr(N or) {
        return Nullable.ofNullable(Nullable.notNullOr(this.nullable, or));
    }

    public Nullable<N> notNullOrLazy(Supplier<N> or) {
        return Nullable.ofNullable(Nullable.notNullOrLazy(this.nullable, or));
    }

    public Nullable<N> ifNotNull(Consumer<? super N> function) {
        if (nullable != null) {
            function.accept(nullable);
        }
        return this;
    }

    public Nullable<N> ifNotNullElse(Consumer<? super N> function, Runnable runnable) {
        if (nullable != null) {
            function.accept(nullable);
        } else {
            runnable.run();
        }
        return this;
    }

    public <N2> Nullable<N2> map(Function<? super N, ? extends N2> mapper) {
        N2 nullable2 = Nullable.map(nullable, mapper);
        return Nullable.ofNullable(nullable2);
    }

    // static methods
    public static <N> boolean isNull(N nullable) {
        return nullable == null;
    }

    // 6 static getter methods
    public static <N> N notNull(N nullable) {
        if (nullable == null) {
            throw new NullPointerException();
        }
        return nullable;
    }

    public static <N> N notNullAs(N nullable, String name) {
        if (nullable == null) {
            throw new NullPointerException("'" + name + "' cannot be null");
        }
        return nullable;
    }

    public static <N, T extends Throwable> N notNull(N nullable, T throwable) throws T {
        Nullable.notNullAs(throwable, "Throwable");
        if (nullable == null) {
            throw throwable;
        }
        return nullable;
    }

    public static <N, T extends Throwable> N notNullLazy(N nullable, Supplier<T> throwable) throws T {
        Nullable.notNullAs(throwable, "Throwable supplier");
        if (nullable == null) {
            throw Nullable.notNullAs(throwable.get(), "Throwable");
        }
        return nullable;
    }

    public static <N> N notNullOr(N object, N or) {
        return object != null ? object : or;
    }

    public static <N> N notNullOrLazy(N object, Supplier<N> or) {
        return object != null ? object : or.get();
    }

    public static <N, N2> N2 map(N nullable, Function<? super N, ? extends N2> mapper) {
        if (nullable == null) {
            return null;
        }
        return mapper.apply(nullable);
    }


    @SafeVarargs
    public static <N> N[] noneNull(N... nullables) {
        Nullable.notNullAs(nullables, "Nullables");

        for (N nullable : nullables) {
            Nullable.notNull(nullable);
        }
        return nullables;
    }

    @SafeVarargs
    public static <N> N[] noneNullAs(String as, N... nullables) {
        Nullable.notNullAs(nullables, "Nullables");

        for (N nullable : nullables) {
            Nullable.notNullAs(nullable, as);
        }
        return nullables;
    }

    @SafeVarargs
    public static <N, T extends Throwable> N[] noneNull(T throwable, N... nullables) throws T {
        Nullable.notNullAs(throwable, "Throwable");
        Nullable.notNullAs(nullables, "Nullables");

        for (N nullable : nullables) {
            Nullable.notNull(nullable, throwable);
        }
        return nullables;
    }

    @SafeVarargs
    public static <N, T extends Throwable> N[] noneNullLazy(Supplier<T> throwable, N... nullables) throws T {
        Nullable.notNullAs(throwable, "Throwable supplier");
        Nullable.notNullAs(nullables, "Nullables");

        for (N nullable : nullables) {
            Nullable.notNullLazy(nullable, throwable);
        }
        return nullables;
    }

    @Override
    public int hashCode() {
        return nullable == null ? NULL_HASH : nullable.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Nullable<?> that)) return false;
        return Objects.equals(this.nullable, that.nullable);
    }

    @Override
    public String toString() {
        return "Nullable(" +
                this.nullable +
                ")";
    }
}

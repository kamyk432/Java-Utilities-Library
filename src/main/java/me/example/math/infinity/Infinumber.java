package me.example.math.infinity;

import me.example.math.operation.DoubleOperations;
import me.example.math.operation.IntegerOperations;
import me.example.math.operation.NumberOperations;
import me.example.optional.Nullable;
import me.example.optional.Optional;

/**
 * This class wraps existing type of Comparable Number and adds 2
 * additional possible states which are {@code Infinity}
 * and {@code NegativeInfinity} and provides basic math operations
 *
 * @param <N> Number's type which has to be comparable like Integer, Double, Long, or BigInteger
 */
public class Infinumber<N extends Number & Comparable<N>> extends Number implements Comparable<Infinumber<N>> {

    private static final int POSITIVE_INFINITY_HASH = 1608715503;
    private static final int NEGATIVE_INFINITY_HASH = 1608715504;

    private static final Infinumber<?> POSITIVE_INFINITY = new Infinumber<>(null, null, InfinitySignum.POSITIVE_INFINITY);
    private static final Infinumber<?> NEGATIVE_INFINITY = new Infinumber<>(null,null, InfinitySignum.NEGATIVE_INFINITY);

    private final N number;
    private final InfinitySignum signum;
    private final NumberOperations<N> operations;

    private Infinumber(N number, NumberOperations<N> operations, InfinitySignum signum) {
        this.number = number;
        this.signum = signum;
        this.operations = operations;
    }

    //todo add more default types
    public static <N extends Number & Comparable<N>> Infinumber<N> finite(N number, NumberOperations<N> operations) {
        Nullable.notNull(number);
        return new Infinumber<>(number, operations, InfinitySignum.FINITE);
    }

    public static Infinumber<Integer> finite(Integer number) {
        return finite(number, IntegerOperations.INSTANCE);
    }

    public static Infinumber<Double> finite(Double number) {
        return finite(number, DoubleOperations.INSTANCE);
    }

    @SuppressWarnings("unchecked")
    public static <N extends Number & Comparable<N>> Infinumber<N> positiveInfinity() {
        return (Infinumber<N>) POSITIVE_INFINITY;
    }

    // convenience method
    public static <N extends Number & Comparable<N>> Infinumber<N> infinity() {
        return positiveInfinity();
    }

    @SuppressWarnings("unchecked")
    public static <N extends Number & Comparable<N>> Infinumber<N> negativeInfinity() {
        return (Infinumber<N>) NEGATIVE_INFINITY;
    }

    public boolean isPositiveInfinity() {
        return signum == InfinitySignum.POSITIVE_INFINITY;
    }

    public boolean isInfinity() {
        return isPositiveInfinity();
    }

    public boolean isNegativeInfinity() {
        return signum == InfinitySignum.NEGATIVE_INFINITY;
    }

    public boolean isFinite() {
        return signum == InfinitySignum.FINITE;
    }

    public Optional<N> getRawNumber() {
        return Optional.when(number, isFinite());
    }

    public InfinitySignum getInfinitySignum() {
        return this.signum;
    }

    public Infinumber<N> add(N number) {
        if (signum != InfinitySignum.FINITE) {
            return this;
        }
        return Infinumber.finite(operations.add(this.number, number), operations);
    }

    public Infinumber<N> subtract(N number) {
        if (signum != InfinitySignum.FINITE) {
            return this;
        }
        return Infinumber.finite(operations.subtract(this.number, number), operations);
    }


    public Infinumber<N> multiply(N number) {

        if (signum == InfinitySignum.FINITE) {
            return Infinumber.finite(operations.multiply(this.number, number), operations);
        }

        // infinity or -infinity

        // multiplier is positive
        if (operations.isPositive(number)) {
            return this;
        }

        // multiplier is negative
        if (operations.isNegative(number)) {
            return signum == InfinitySignum.POSITIVE_INFINITY ? negativeInfinity() : infinity();
        }

        // multiplier is zero
        return Infinumber.finite(operations.zero(), operations);
    }

//    public Infinumber mult

    public Infinumber<N> divide(N number) {
        if (operations.isZero(number)) {
            throw new ArithmeticException("Dividing by 0");
        }

        if (signum == InfinitySignum.FINITE) {
            return Infinumber.finite(operations.divide(this.number, number), operations);
        }

        // infinity or -infinity

        // divider is positive
        if (operations.isPositive(number)) {
            return this;
        }
        // divider is negative
        else {
            return signum == InfinitySignum.POSITIVE_INFINITY ? negativeInfinity() : infinity();
        }
    }

    public Infinumber<N> increment() {
        return this.add(operations.one());
    }

    public Infinumber<N> decrement() {
        return this.subtract(operations.one());
    }

    public boolean isGreaterThan(N other) {
        return compare(this, other) > 0;
    }

    public boolean isGreaterThan(Infinumber<N> other) {
        return compare(this, other) > 0;
    }

    public boolean isGreaterOrEqual(N other) {
        return compare(this, other) >= 0;
    }

    public boolean isGreaterOrEqual(Infinumber<N> other) {
        return compare(this, other) >= 0;
    }

    public boolean isEqual(N other) {
        return compare(this, other) == 0;
    }

    public boolean isEqual(Infinumber<N> other) {
        return compare(this, other) == 0;
    }

    public boolean isSmallerOrEqual(N other) {
        return compare(this, other) <= 0;
    }

    public boolean isSmallerOrEqual(Infinumber<N> other) {
        return compare(this, other) <= 0;
    }

    public boolean isSmallerThan(N other) {
        return compare(this, other) < 0;
    }

    public boolean isSmallerThan(Infinumber<N> other) {
        return compare(this, other) < 0;
    }

    public Infinumber<N> max(Infinumber<N> other) {
        return this.isSmallerThan(other) ? other : this;
    }

    public Infinumber<N> max(N other) {
        return this.isSmallerThan(other) ? Infinumber.finite(other, operations) : this;
    }

    public Infinumber<N> min(Infinumber<N> other) {
        return this.isGreaterThan(other) ? other : this;
    }

    public Infinumber<N> min(N other) {
        return this.isGreaterThan(other) ? Infinumber.finite(other, operations) : this;
    }

    @Override
    public int intValue() {
        return switch (signum) {
            case FINITE -> number.intValue();
            case POSITIVE_INFINITY -> Integer.MAX_VALUE;
            case NEGATIVE_INFINITY -> Integer.MIN_VALUE;
        };
    }

    @Override
    public long longValue() {
        return switch (signum) {
            case FINITE -> number.longValue();
            case POSITIVE_INFINITY -> Long.MAX_VALUE;
            case NEGATIVE_INFINITY -> Long.MIN_VALUE;
        };
    }

    @Override
    public float floatValue() {
        return switch (signum) {
            case FINITE -> number.floatValue();
            case POSITIVE_INFINITY -> Float.POSITIVE_INFINITY;
            case NEGATIVE_INFINITY -> Float.NEGATIVE_INFINITY;
        };
    }

    @Override
    public double doubleValue() {
        return switch (signum) {
            case FINITE -> number.doubleValue();
            case POSITIVE_INFINITY -> Double.POSITIVE_INFINITY;
            case NEGATIVE_INFINITY -> Double.NEGATIVE_INFINITY;
        };
    }

    // COMPARING
    public static <N extends Number & Comparable<N>> int compare(Infinumber<N> number1, Infinumber<N> number2) {
        InfinitySignum signum1 = number1.signum;
        InfinitySignum signum2 = number2.signum;

        if (signum1 != signum2) {
            return signum1.compareTo(signum2);
        }

        // both numbers are finite
        if (signum1 == InfinitySignum.FINITE) {
            return number1.number.compareTo(number2.number);
        }

        // both numbers are either infinity or -infinity
        return 0;
    }

    public static <N extends Number & Comparable<N>> int compare(Infinumber<N> number1, N number2) {
        Nullable.notNull(number1);
        Nullable.notNull(number2);
        InfinitySignum signum1 = number1.signum;

        if (signum1 == InfinitySignum.POSITIVE_INFINITY) {
            return 1;
        }

        if (signum1 == InfinitySignum.NEGATIVE_INFINITY) {
            return -1;
        }

        return number1.number.compareTo(number2);
    }

    public static <N extends Number & Comparable<N>> int compare(N number1, Infinumber<N> number2) {
        return -compare(number2, number1); // inverting result of existing method
    }

    @Override
    public int compareTo(Infinumber<N> other) {
        return compare(this, other);
    }

    public int compareTo(N other) {
        return compare(this, other);
    }

    @Override
    public int hashCode() {
        return switch (signum) {
            case POSITIVE_INFINITY -> POSITIVE_INFINITY_HASH;
            case NEGATIVE_INFINITY -> NEGATIVE_INFINITY_HASH;
            case FINITE -> number.hashCode();
        };
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Infinumber<?> that)) return false;
        if (this.signum != that.signum) {
            return false;
        }
        if (signum != InfinitySignum.FINITE) {
            return true;
        }
        return this.number.equals(that.number);
    }

    @Override
    public String toString() {
        return switch (signum) {
            case NEGATIVE_INFINITY -> "-infinity";
            case POSITIVE_INFINITY -> "infinity";
            case FINITE -> number.toString();
        };
    }
}
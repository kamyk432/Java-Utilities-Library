package me.example.math.operation;

import java.util.Comparator;

public interface NumberOperations<N extends Number> extends Comparator<N> {


    // basic operations
    N add(N a, N b);

    N subtract(N a, N b);

    N divide(N a, N b);

    N multiply(N a, N b);

    N modulo(N a, N b);

    // getter methods

    N one();

    N zero();

    N minusOne();

    default boolean isEqual(N number1, N number2) {
        return compare(number1, number2) == 0;
    }

    default boolean isGreater(N number1, N number2) {
        return compare(number1, number2) > 0;
    }

    default boolean isGreaterOrEqual(N number1, N number2) {
        return compare(number1, number2) >= 0;
    }

    default boolean isSmaller(N number1, N number2) {
        return compare(number1, number2) < 0;
    }

    default boolean isSmallerOrEqual(N number1, N number2) {
        return compare(number1, number2) <= 0;
    }

    // sign operations
    default int sign(N number) {
        return compare(number, zero());
    }

    default boolean isNegative(N number) {
        return sign(number) < 0;
    }

    default boolean isPositive(N number) {
        return sign(number) > 0;
    }

    default boolean isNonPositive(N number) {
        return sign(number) <= 0;
    }

    default boolean isNonNegative(N number) {
        return sign(number) >= 0;
    }

    default boolean isZero(N number) {
        return sign(number) == 0;
    }

}

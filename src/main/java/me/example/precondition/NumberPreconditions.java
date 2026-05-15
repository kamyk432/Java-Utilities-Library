package me.example.precondition;
//todo
public final class NumberPreconditions {

    private NumberPreconditions() {
    }

    public static boolean isIndex(int index, int size) {
        return 0 <= index && index < size;
    }

    public static int index(int index, int size) {
        if (!isIndex(index, size)) {
            throw new IllegalArgumentException("Index " + index + " is out of bounds for size " + size);
        }
        return index;
    }

    /**
     * @param number: inclusive
     * @param lower: exclusive
     */
    public static <N extends Number & Comparable<N>> N inBounds(N number, N lower, N upper) {

//        smallerThan(lower, upper);//todo validacja parametrow lower & upper

        if (number.compareTo(lower) >= 0 || number.compareTo(upper) < 0) {
            throw new IllegalArgumentException("Number has to be in bounds: [" + lower + ", " + upper + "); Given number: " + number);
        }
        return number;
    }

    public static <N extends Number & Comparable<N>> N smallerThan(N number, N comparison) {
        if (number.compareTo(comparison) >= 0) {
            throw new IllegalArgumentException("Number has to be smaller than " + comparison + "; Given number: " + number);
        }
        return number;
    }

    public static <N extends Number & Comparable<N>> N smallerOrEqual(N number, N comparison) {
        if (number.compareTo(comparison) > 0) {
            throw new IllegalArgumentException("Number has to be smaller or equal to " + comparison + "; Given number: " + number);
        }
        return number;
    }

    public static <N extends Number & Comparable<N>> N greaterThan(N number, N comparison) {
        if (number.compareTo(comparison) <= 0) {
            throw new IllegalArgumentException("Number has to be greater than " + comparison + "; Given number: " + number);
        }
        return number;
    }

    public static <N extends Number & Comparable<N>> N greaterOrEqual(N number, N comparison) {
        if (number.compareTo(comparison) < 0) {
            throw new IllegalArgumentException("Number has to be greater or equal to " + comparison + "; Given number: " + number);
        }
        return number;
    }

    public static int negative(int value) {
        if (value >= 0) {
            throw new IllegalArgumentException("Value has to be negative");
        }
        return value;
    }

    public static int nonNegative(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Value has to be non-negative");
        }
        return value;
    }

    public static int positive(int value) {
        if (value <= 0) {
            throw new IllegalArgumentException("Value has to be positive");
        }
        return value;
    }

    public static int nonPositive(int value) {
        if (value > 0) {// value should/expeected to be non-positive. received, provider, actual valie: 3
            throw new IllegalArgumentException("Value has to be non-positive. ");
        }
        return value;
    }
}
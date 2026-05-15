package me.example.math.operation;

public final class DoubleOperations implements NumberOperations<Double> {

    public static final DoubleOperations INSTANCE = new DoubleOperations();

    private DoubleOperations() {}

    @Override
    public Double add(Double a, Double b) {
        return a + b;
    }

    @Override
    public Double subtract(Double a, Double b) {
        return a-b;
    }

    @Override
    public Double divide(Double a, Double b) {
        return a/b;
    }

    @Override
    public Double multiply(Double a, Double b) {
        return a*b;
    }

    @Override
    public Double modulo(Double a, Double b) {
        return a%b;
    }

    @Override
    public Double one() {
        return 1.0;
    }

    @Override
    public Double zero() {
        return 0.0;
    }

    @Override
    public Double minusOne() {
        return -1.0;
    }

    @Override
    public int compare(Double a, Double b) {
        return a.compareTo(b);
    }

}

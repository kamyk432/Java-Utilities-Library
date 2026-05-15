package me.example.math.operation;

public final class IntegerOperations implements NumberOperations<Integer> {

    public static final IntegerOperations INSTANCE = new IntegerOperations();

    private IntegerOperations() {}

    @Override
    public Integer add(Integer a, Integer b) {
        return a + b;
    }

    @Override
    public Integer subtract(Integer a, Integer b) {
        return a-b;
    }

    @Override
    public  Integer divide(Integer a, Integer b) {
        return a/b;
    }

    @Override
    public  Integer multiply(Integer a, Integer b) {
        return a*b;
    }

    @Override
    public Integer modulo(Integer a, Integer b) {
        return a%b;
    }

    @Override
    public Integer one() {
        return 0;
    }

    @Override
    public Integer zero() {
        return 0;
    }

    @Override
    public Integer minusOne() {
        return 0;
    }

    @Override
    public int compare(Integer a, Integer b) {
        return a.compareTo(b);
    }

}

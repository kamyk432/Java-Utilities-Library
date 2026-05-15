package me.example.math.evaluation.expression;

// 1 - 1 - 3 => (1 minus 1) minus 3
// 1 - 2 * 3 => 1 minus (

public class Expression {

    private final String left;
    private final String operator;
    private final String right;

    public Expression(String left, String operator, String right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public String getLeft() {
        return left;
    }

    public String getOperator() {
        return operator;
    }

    public String getRight() {
        return right;
    }
}

package me.example.math.evaluation;

import me.example.math.evaluation.expression.Expression;

public class Evaluator {

    // 1 + 1 + 3 - 3 => 1 + (1+3-3)
    // 1 + 2 * 5 - 7 => 1 + (2 * 5 - 7)
    // 1 - 2 * 5 - 7 => 1 - (



    public static int evaluateInt(String string) {
        StringBuilder word = new StringBuilder();
        Expression expression;
        for (char c : string.toCharArray()) {
            if (c == ' ') {
                continue;
            }
        }
        return 0;
    }

}

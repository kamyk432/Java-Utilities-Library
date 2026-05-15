package me.example.utility;

import java.util.regex.Pattern;

public final class Patterns {

    private Patterns() {}

    public static Pattern ofLiteral(String literal) {
        return Pattern.compile(Pattern.quote(literal));
    }

}

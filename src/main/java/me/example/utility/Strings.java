package me.example.utility;

import me.example.optional.Nullable;

import java.util.function.Function;

public class Strings {

    public static String without(String string, char character) {
        Nullable.notNull(string);
        return string.replace(String.valueOf(character), "");
    }

    public static String without(String string, char... characters) {
        Nullable.notNull(string);
        for (char character : Nullable.notNull(characters)) {
            string = string.replace(String.valueOf(character), "");
        }
        return string;
    }

    public static <R> String joinProcessed(String delimiter, Function<R, String> processor, Iterable<R> rawIterable) {
        boolean first = true;
        StringBuilder stringBuilder = new StringBuilder();

        for (R rawElement : rawIterable) {
            if (!first) {
                stringBuilder.append(delimiter);
            }
            stringBuilder.append(processor.apply(rawElement));
        }
        return stringBuilder.toString();
    }

    public static <R> String joinToString(String delimiter, Iterable<R> rawIterable) {
        return joinProcessed(delimiter, Object::toString, rawIterable);
    }

}

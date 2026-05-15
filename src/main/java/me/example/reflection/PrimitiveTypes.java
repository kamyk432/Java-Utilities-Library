package me.example.reflection;

import me.example.optional.Nullable;

public final class PrimitiveTypes {

    private PrimitiveTypes() {}

    /**
     * @throws IllegalArgumentException if {@code clazz} is not a primitive
     */
    public static Class<?> toWrapper(Class<?> clazz) {
        Nullable.notNull(clazz);
        if (!clazz.isPrimitive()) {
            throw new IllegalArgumentException("Given class is not a primitive");
        }
        return toWrapperIfPrimitive(clazz);
    }

    /**
     * @throws IllegalArgumentException if {@code clazz} is not a primitive wrapper
     */
    public static Class<?> toPrimitive(Class<?> clazz) {
        Nullable.notNull(clazz);
        Class<?> unboxed = toPrimitiveIfWrapper(clazz);
        if (clazz.isPrimitive() || !unboxed.isPrimitive()) {
            throw new IllegalArgumentException("Given class is not a primitive wrapper");
        }
        return unboxed;
    }

    public static Class<?> toWrapperIfPrimitive(Class<?> clazz) {
        Nullable.notNull(clazz);
        if (clazz == int.class) return Integer.class;
        if (clazz == long.class) return Long.class;
        if (clazz == double.class) return Double.class;
        if (clazz == float.class) return Float.class;
        if (clazz == boolean.class) return Boolean.class;
        if (clazz == char.class) return Character.class;
        if (clazz == byte.class) return Byte.class;
        if (clazz == short.class) return Short.class;
        return clazz;
    }

    public static Class<?> toPrimitiveIfWrapper(Class<?> clazz) {
        Nullable.notNull(clazz);
        if (clazz == Integer.class) return int.class;
        if (clazz == Long.class) return long.class;
        if (clazz == Double.class) return double.class;
        if (clazz == Float.class) return float.class;
        if (clazz == Boolean.class) return boolean.class;
        if (clazz == Character.class) return char.class;
        if (clazz == Byte.class) return byte.class;
        if (clazz == Short.class) return short.class;
        return clazz;
    }


}

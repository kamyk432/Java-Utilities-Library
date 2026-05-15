//package me.example.optional;
//
//import java.util.NoSuchElementException;
//import java.util.function.IntConsumer;
//import java.util.function.Supplier;
//
 //todo
//public class OptionalInteger {
//
//    private static final int EMPTY_HASH = 1_541_239_762;
//    private static final OptionalInteger EMPTY = new OptionalInteger(0, false);
//
//    private final int value;
//    private final boolean present;
//
//    private OptionalInteger(int value, boolean present) {
//        this.value = value;
//        this.present = present;
//    }
//
//    public static OptionalInteger of(int value) {
//        return new OptionalInteger(value, true);
//    }
//
//    public static OptionalInteger empty() {
//        return EMPTY;
//    }
//
//    public boolean isPresent() {
//        return present;
//    }
//
//    public boolean isEmpty() {
//        return !present;
//    }
//
//    public void ifPresent(IntConsumer function) {
//        if (present) {
//            function.accept(value);
//        }
//    }
//
//    public void ifPresentOrElse(IntConsumer ifPresent, Runnable orElse) {
//        if (present) {
//            ifPresent.accept(value);
//        } else {
//            orElse.run();
//        }
//    }
//
//    public int getOrThrow() {
//        if (!present) {
//            throw new NoSuchElementException("Cannot execute get(); Optional Integer is empty");
//        }
//        return value;
//    }
//
//    public <E extends Throwable> int getOrThrow(E throwable) throws Throwable {
//        if (!present) {
//            throw throwable;
//        }
//        return value;
//    }
//
//    public <E extends Throwable> int getOrThrow(Supplier<E> throwableSupplier) throws E {
//        if (!present) {
//            throw throwableSupplier.get();
//        }
//        return value;
//    }
//
//    @Override
//    public String toString() {
//        if (present) {
//            return "OptionalInteger{"+value+"}";
//        }
//        return "OptionalInteger{empty}";
//    }
//
//    @Override
//    public boolean equals(Object object) {
//        if (!(object instanceof OptionalInteger that)) return false;
//        if (this.present && that.present) {
//            return this.value == that.value;
//        }
//        return this.present == that.present;
//    }
//
//    @Override
//    public int hashCode() {
//        return present ? value : EMPTY_HASH;
//    }
//}

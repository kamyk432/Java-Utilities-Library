package me.example.reflection;

import me.example.exception.runtime.UnreachableCodeException;
import me.example.optional.Nullable;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public final class Generations {

    private Generations() {}

    /**
     * Returns a number of generations that exists between 2 given classes
     * <br><br>
     * Examples:
     *      <ul>
     *      <li>{@code (Integer.class, Integer.class) -> 0}</li>
     *      <li>{@code (Integer.class, Number.class) -> 1}</li>
     *      <li>{@code (Integer.class, Object.class) -> 2}</li>
     *      <li>{@code (Object.class, Integer.class) -> -2}</li>
     *      <li>{@code (Integer.class, String.class) -> null}</li>
     *      <li>{@code (String.class, Integer.class) -> null}</li>
     *      </ul>
     *
     * @param source the starting class that's expected to be younger
     * @param target the target class that's expected to be older and reached when going up from {@code source} class
     * @return generational difference between 2 classes
     * <ul>
     *     <li>{@code 0} if {@code source} and {@code target} are equal
     *     <li>{@code positive} if {@code source} is younger than {@code target}
     *     <li>{@code negative} if {@code source} is older than {@code target}
     *     <li>{@code null} if {@code source} and {@code target} are not related linearly
     * </ul>
     **/
    public static Integer generationalDifference(Class<?> source, Class<?> target) {

        Nullable.notNull(source);
        Nullable.notNull(target);

        // same class
        if (source == target) {
            return 0;
        }

        boolean swapped;
        if (target.isAssignableFrom(source)) {
            // source is younger
            swapped = false;
        } else if (source.isAssignableFrom(target)) {
            // source is older
            Class<?> temp = target;
            target = source;
            source = temp;
            swapped = true;
        } else {
            // not linearly related
            return null;
        }

        Set<Class<?>> currentLevel = Set.of(source);
        Set<Class<?>> alreadyVisited = new HashSet<>();
        alreadyVisited.add(source);
        for (int level = 1; !currentLevel.isEmpty(); level++) {

            // each iteration will go up a level, e.g.

            // 1. ArrayList

            // 2. AbstractList, List, RandomAccess, Cloneable, Serializable

            // 3. Collection, AbstractCollection -> notice that even though AbstractList
            // implements List, List does not appear more than once (purpose of Set<Class<?>> alreadyVisited)
            // this is to save unnecessary calculations when stumbling upon interfaces
            // which appear multiple times in a tree


            Set<Class<?>> nextLevel = new HashSet<>();
            for (Class<?> currentClazz : currentLevel) {

                // for each class in current level,
                // check the classes its extending or implementing
                // if the parent class is found, return immediately
                // otherwise, add the found classes to the next level


                // super-class
                Class<?> superclass = currentClazz.getSuperclass();
                if (superclass != null && !alreadyVisited.contains(superclass)) {
                    if (superclass == target) {
                        return swapped ? -level : level;
                    }
                    nextLevel.add(superclass);
                    alreadyVisited.add(superclass);
                }

                // all interfaces
                for (Class<?> iface : currentClazz.getInterfaces()) {
                    if (!alreadyVisited.contains(iface)) {
                        if (iface == target) {
                            return swapped ? -level : level;
                        }
                        nextLevel.add(iface);
                        alreadyVisited.add(iface);
                    }
                }
            }
            // if no class was found, move to the next level
            currentLevel = nextLevel;
        }
        // the loop should never exit naturally
        throw new UnreachableCodeException();
    }

    public static Set<Class<?>> getSupers(Class<?> clazz) {
        Set<Class<?>> supers = new HashSet<>();

        Class<?> superClazz = clazz.getSuperclass();
        if (superClazz != null) {
            supers.add(superClazz);
        }

        supers.addAll(Arrays.asList(clazz.getInterfaces()));
        return supers;
    }

    private static Class<?> findClosestRelative(Class<?> clazz, Collection<Class<?>> candidates, boolean allowChildren, boolean allowParents, boolean allowSelf) {
        int smallestDistance = 0; // minDistance is insignificant as long as closestRelative == null
        Class<?> closestRelative = null;

        for (Class<?> candidate : candidates) {
            Integer difference = Generations.generationalDifference(clazz, candidate);

            if (difference == null) { // unrelated
                continue;
            }

            if (difference < 0) { // the found class is a child
                if (!allowChildren) {
                    continue;
                }
                int distance = -difference;
                if (closestRelative == null || distance < smallestDistance) {
                    closestRelative = candidate;
                    smallestDistance = distance;
                }
                continue;
            }

            if (difference > 0) { // the found class is a parent
                if (!allowParents) {
                    continue;
                }
                if (closestRelative == null || difference < smallestDistance) {
                    closestRelative = candidate;
                    smallestDistance = difference;
                }
                continue;
            }

            // difference = 0 ; the found class is equal
            if (!allowSelf) {
                continue;
            }
            return candidate;
        }
        // return the result or null if nothing was found
        return closestRelative;
    }

    public static Class<?> findClosestParent(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, false, true, false);
    }
    public static Class<?> findClosestParentOrSelf(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, false, true, true);
    }

    public static Class<?> findClosestChild(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, true, false, false);
    }

    public static Class<?> findClosestChildOrSelf(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, true, false, true);
    }

    public static Class<?> findClosestRelative(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, true, true, false);
    }

    public static Class<?> findClosestRelativeOrSelf(Class<?> clazz, Collection<Class<?>> candidates) {
        return findClosestRelative(clazz, candidates, true, true, true);
    }

}
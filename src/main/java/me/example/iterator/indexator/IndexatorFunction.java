package me.example.iterator.indexator;



import java.util.Random;
/**
 * Four default indexator function implementations and their example sequences.
 * <ul>
 *   <li><b>normal</b>:
 *     <ul>
 *       <li>ascending: (0, 1, 2, 2, 2, 2, ...)</li>
 *       <li>descending: (2, 1, 0, 0, 0, 0, ...)</li>
 *     </ul>
 *   </li>
 *
 *   <li><b>loop</b>:
 *     <ul>
 *       <li>ascending: (0, 1, 2, 0, 1, 2, 0, ...)</li>
 *       <li>descending: (2, 1, 0, 2, 1, 0, 2, ...)</li>
 *     </ul>
 *   </li>
 *
 *   <li><b>ping-pong</b>:
 *     <ul>
 *       <li>ascending: (0, 1, 2, 1, 0, 1, 2, ...)</li>
 *       <li>descending: (1, 0, 1, 2, 1, 0, 1, ...)</li>
 *     </ul>
 *   </li>
 *
 *   <li><b>random</b>:
 *     <ul>
 *       <li>(1, 2, 1, 0, 2, 2, 1, ...)</li>
 *     </ul>
 *   </li>
 * </ul>
 */
public interface IndexatorFunction {

    int next(int index, int length);

    static IndexatorFunction normal() {
        return normal(true);
    }

    static IndexatorFunction normal(final boolean ascending) {
        return (index, length) -> {
            if (ascending && index < length-1) {
                return index + 1;
            }
            if (!ascending && index > 0) {
                return index - 1;
            }
            return index;
        };
    }

    static IndexatorFunction loop() {
        return loop(true);
    }

    static IndexatorFunction loop(final boolean ascending) {
        return (index, length) -> {
            if (ascending) {
                // if index gets to == length, it turns to 0
                return (index + 1) % length;
            }

            // descending
            if (index == 0) {
                return length - 1;
            } else {
                return index - 1;
            }
        };
    }

    static IndexatorFunction pingPong() {
        return pingPong(true);
    }

    static IndexatorFunction pingPong(final boolean ascending) {
        return new IndexatorFunction() {

            private boolean isAscending = ascending;

            @Override
            public int next(int index, int length) {

                if (isAscending) {
                    if (index == length - 1) {
                        isAscending = false;
                        return index - 1;
                    } else {
                        return index + 1;
                    }
                }

                // descending

                if (index == 0) {
                    isAscending = true;
                    return index + 1;
                } else {
                    return index - 1;
                }
            }
        };
    }

    static IndexatorFunction random(final Random random) {
        return (index, length) -> random.nextInt(length);
    }

}

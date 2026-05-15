package me.example.math.infinity;

public enum InfinitySignum {

    NEGATIVE_INFINITY(-1),
    FINITE(0),
    POSITIVE_INFINITY(1);

    private final int signum;
    
    InfinitySignum(int signum) {
        this.signum = signum;
    }
    
    public InfinitySignum opposite() {
        return fromSignum(-signum);
    }

    public int signum() {
        return this.signum;
    }

    public static InfinitySignum fromSignum(int signum) {
        if (signum > 0) {
            return POSITIVE_INFINITY;
        }
        if (signum < 0) {
            return NEGATIVE_INFINITY;
        }
        return FINITE;
    }
}

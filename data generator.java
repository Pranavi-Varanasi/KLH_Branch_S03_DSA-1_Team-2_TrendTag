// TrendTag | Data generator (linear congruential generator)

public class Lcg {
    // next = (A * x + C) mod M
    // Replace A, C, M with the values given by the course.
    static final long A = 1103515245L;
    static final long C = 12345L;
    static final long M = 1L << 31;

    private long x;

    Lcg(long seed) {
        x = seed % M;
    }

    long next() {
        x = (A * x + C) % M;
        return x;
    }

    // A number from 0 to bound-1. The higher bits are used because they are more random.
    int nextInt(int bound) {
        return (int) ((next() >> 16) % bound);
    }

    static final String[] VOCABULARY = {
        "finalipl", "iplfinal", "dsa", "java", "klh", "coding", "ai", "music", "cricket", "news"
    };

    String[] tags(int n) {
        String[] result = new String[n];
        for (int i = 0; i < n; i++) result[i] = VOCABULARY[nextInt(VOCABULARY.length)];
        return result;
    }

    // Sorted timestamps in seconds
    int[] timestamps(int n, int maxGap) {
        int[] result = new int[n];
        int time = 0;
        for (int i = 0; i < n; i++) {
            time += nextInt(maxGap);
            result[i] = time;
        }
        return result;
    }

    public static void main(String[] args) {
        Lcg g = new Lcg(42);
        for (String tag : g.tags(5)) System.out.println(tag);
    }
}
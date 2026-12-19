import java.util.Locale;
import java.util.Random;

public class Benchmark {
    private static final int F = 8;
    private static final int WARMUPS = 5;
    private static final int RUNS = 7;
    private static final Random random = new Random(703);
    private static volatile long result; // Keep the solver's return value observable.

    @FunctionalInterface
    private interface Solver {
        long solve(int[] r, int fee);
    }

    public static void main(String[] args) {
        measure("solveDC", Causeway::solveDC,
                new int[]{16, 17, 18, 19, 20, 21}, "n increases by 1", 2);
        measure("solveDP", Causeway::solveDP,
                new int[]{500, 1000, 2000, 4000, 8000, 16000}, "n doubles", 4);
        measure("solveGreedy", Causeway::solveGreedy,
                new int[]{100000, 200000, 400000, 800000, 1600000, 3200000}, "n doubles", 2);
    }

    private static void measure(String name, Solver solver, int[] sizes,
                                String step, int expectedFactor) {
        long first = 0;
        long last = 0;
        for (int n : sizes) {
            // Generate one random array per size, outside the timed region.
            int[] r = new int[n];
            for (int i = 0; i < n; i++) {
                r[i] = 1 + random.nextInt(9);
            }

            // Give the JVM extra time to compile the solver at the first size.
            int warmups = n == sizes[0] ? 50 : WARMUPS;
            for (int i = 0; i < warmups; i++) {
                result = solver.solve(r, F);
            }

            long best = Long.MAX_VALUE;
            for (int i = 0; i < RUNS; i++) {
                long start = System.nanoTime();
                long cost = solver.solve(r, F);
                long elapsed = System.nanoTime() - start;
                result = cost;
                best = Math.min(best, elapsed);
            }

            if (n == sizes[0]) first = best;
            last = best;
            System.out.printf(Locale.ROOT, "%s, %d, %.6f%n", name, n, best / 1_000_000.0);
        }

        // Keep the growth comparison separate from the 18 timing rows.
        double growth = Math.pow((double) last / first, 1.0 / (sizes.length - 1));
        System.err.printf(Locale.ROOT,
                "%s when %s: geometric mean %.2fx, expected about %dx%n",
                name, step, growth, expectedFactor);
    }
}

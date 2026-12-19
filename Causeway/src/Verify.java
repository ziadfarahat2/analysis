import java.util.Random;

public class Verify {

    static final int F = 8;

    // Checks every possible partition
    static long bruteForce(int[] r) {
        long best = Long.MAX_VALUE;

        int plans = 1 << (r.length - 1);

        for (int mask = 0; mask < plans; mask++) {

            long cost = 0;
            int start = 0;
            int max = 0;

            for (int i = 0; i < r.length; i++) {

                max = Math.max(max, r[i]);

                // End the crew if there is a cut
                // or we reached the final segment
                if (i == r.length - 1 ||
                        (mask & (1 << i)) != 0) {

                    cost += F + (long) (i - start + 1) * max;

                    start = i + 1;
                    max = 0;
                }
            }

            best = Math.min(best, cost);
        }

        return best;
    }

    public static void main(String[] args) {

        Random random = new Random(703);

        int dc = 0;
        int dp = 0;
        int greedy = 0;

        for (int t = 0; t < 10000; t++) {

            // Random array length between 1 and 8
            int[] r = new int[1 + random.nextInt(8)];

            // Random values between 1 and 9
            for (int i = 0; i < r.length; i++) {
                r[i] = 1 + random.nextInt(9);
            }

            long best = bruteForce(r);

            if (Causeway.solveDC(r, F) != best) {
                dc++;
            }

            if (Causeway.solveDP(r, F) != best) {
                dp++;
            }

            if (Causeway.solveGreedy(r, F) != best) {
                greedy++;
            }
        }

        System.out.println("DC errors = " + dc);
        System.out.println("DP errors = " + dp);
        System.out.println("Greedy errors = " + greedy);
    }
}
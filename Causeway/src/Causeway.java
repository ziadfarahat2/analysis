public class Causeway {

    // 1. Divide and Conquer
    public static long solveDC(int[] r, int F) {
        return prefixCost(r, F, r.length);
    }

    private static long prefixCost(int[] r, int F, int end) {
        if (end == 0) return 0;

        long best = Long.MAX_VALUE;
        int max = 0;

        for (int start = end - 1; start >= 0; start--) {
            max = Math.max(max, r[start]);

            long crew = F + (long) (end - start) * max;

            best = Math.min(best,
                    prefixCost(r, F, start) + crew);
        }

        return best;
    }

    // 2. Dynamic Programming
    public static long solveDP(int[] r, int F) {
        long[] dp = new long[r.length + 1];
        dp[0] = 0;

        for (int end = 1; end <= r.length; end++) {
            dp[end] = Long.MAX_VALUE;
            int max = 0;

            for (int start = end - 1; start >= 0; start--) {
                max = Math.max(max, r[start]);

                long crew = F + (long) (end - start) * max;

                dp[end] = Math.min(dp[end],
                        dp[start] + crew);
            }
        }

        return dp[r.length];
    }

    // 3. Greedy
    public static long solveGreedy(int[] r, int F) {
        if (r.length == 0) return 0;

        long finished = 0;
        int start = 0;
        int max = r[0];

        for (int i = 1; i < r.length; i++) {
            int newMax = Math.max(max, r[i]);

            long current = F + (long) (i - start) * max;

            long extended = F + (long) (i - start + 1)
                    * newMax;

            if (extended <= current + F + r[i]) {
                max = newMax;
            } else {
                finished += current;
                start = i;
                max = r[i];
            }
        }

        return finished + F + (long) (r.length - start) * max;
    }

    public static void main(String[] args) {
    int[] r = {2, 5, 1, 1};
    int F = 8;

    long dc = solveDC(r, F);
    long dp = solveDP(r, F);
    long greedy = solveGreedy(r, F);

    System.out.println("Input: " + java.util.Arrays.toString(r));
    System.out.println("F = " + F);
    System.out.println("-----------------------------");
    System.out.println("Divide and Conquer: " + dc);
    System.out.println("Dynamic Programming: " + dp);
    System.out.println("Greedy: " + greedy);
    System.out.println("-----------------------------");

    if (dc == dp && dp == greedy) {
        System.out.println("All methods agree.");
    } else {
        System.out.println("Methods disagree!");
    }
}

}




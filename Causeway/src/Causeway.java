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

    // 4. Divisive divide and conquer
    public static long solveDCSplit(int[] r, int F) {
        return split(r, F, 0, r.length).prefix[r.length];
    }

    // Entry k gives the minimum cost for the first or last k segments.
    // Each call owns its result. A length of zero costs zero.
    private static final class Costs {
        final long[] prefix;
        final long[] suffix;

        Costs(int length) {
            prefix = new long[length + 1];
            suffix = new long[length + 1];
        }
    }

    // Work on the half-open interval [lo, hi).
    private static Costs split(int[] r, int F, int lo, int hi) {
        int n = hi - lo;
        Costs costs = new Costs(n);
        if (n == 0) return costs;
        if (n == 1) {
            costs.prefix[1] = costs.suffix[1] = (long) F + r[lo];
            return costs;
        }

        int mid = lo + n / 2;
        int a = mid - lo;
        int b = hi - mid;
        Costs left = split(r, F, lo, mid);
        Costs right = split(r, F, mid, hi);

        // Either cut at mid or choose one crew covering [i, j] across mid.
        long best = left.prefix[a] + right.suffix[b];
        int leftMax = 0;
        for (int i = mid - 1; i >= lo; i--) {
            leftMax = Math.max(leftMax, r[i]);
            int max = leftMax;
            for (int j = mid; j < hi; j++) {
                max = Math.max(max, r[j]);
                long crew = F + (long) (j - i + 1) * max;
                long total = left.prefix[i - lo] + crew + right.suffix[hi - j - 1];
                best = Math.min(best, total);
            }
        }
        costs.prefix[n] = costs.suffix[n] = best;

        // Prepare the shorter prefixes and suffixes needed by the parent.
        System.arraycopy(left.prefix, 0, costs.prefix, 0, a + 1);
        System.arraycopy(right.suffix, 0, costs.suffix, 0, b + 1);
        extend(r, F, costs.prefix, a, lo, 1);
        extend(r, F, costs.suffix, b, hi - 1, -1);
        return costs;
    }

    // Grow from either edge. Try every length of the crew at the new end.
    private static void extend(int[] r, int F, long[] edge, int known,
                               int origin, int direction) {
        int n = edge.length - 1;
        for (int len = known + 1; len < n; len++) {
            long best = Long.MAX_VALUE;
            int max = 0;
            for (int k = len - 1; k >= 0; k--) {
                max = Math.max(max, r[origin + direction * k]);
                long crew = F + (long) (len - k) * max;
                best = Math.min(best, edge[k] + crew);
            }
            edge[len] = best;
        }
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




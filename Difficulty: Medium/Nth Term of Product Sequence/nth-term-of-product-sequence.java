class Solution {
    static final long MOD = 1_000_000_007;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;

        if (n < k) return arr[n];

        long[] dp = new long[n + 1];

        long product = 1;
        int zeros = 0;

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;

            if (dp[i] == 0) zeros++;
            else product = (product * dp[i]) % MOD;
        }

        for (int i = k; i <= n; i++) {

            dp[i] = (zeros > 0) ? 0 : product;

            long old = dp[i - k];

            if (old == 0) zeros--;
            else product = (product * modInverse(old)) % MOD;

            if (dp[i] == 0) zeros++;
            else product = (product * dp[i]) % MOD;
        }

        return (int) dp[n];
    }

    private long modInverse(long x) {
        return power(x, MOD - 2);
    }

    private long power(long x, long y) {
        long result = 1;

        while (y > 0) {
            if ((y & 1) == 1)
                result = (result * x) % MOD;

            x = (x * x) % MOD;
            y >>= 1;
        }

        return result;
    }
}
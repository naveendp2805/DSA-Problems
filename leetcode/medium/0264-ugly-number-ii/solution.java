class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;

        int p2 = 0, p3 = 0, p5 = 0;

        for(int i=1; i<n; i++) {

            int a = dp[p2] * 2;
            int b = dp[p3] * 3;
            int c = dp[p5] * 5;

            int min = Math.min(a, Math.min(b, c));

            dp[i] = min;

            if(min == a) p2++;
            if(min == b) p3++;
            if(min == c) p5++;
        }

        return dp[n-1];
    }
}
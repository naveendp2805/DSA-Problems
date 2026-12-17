class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[][] pre = new int[n][2];
        int[][] suf = new int[n][2];

        pre[0][0] = 1;
        int ans = 1;

        for (int i = 1; i < n; i++) {
            int diff = nums[i] - nums[i - 1];

            if (i > 1 && pre[i - 1][1] == diff) {
                pre[i][0] = pre[i - 1][0] + 1;
            } else {
                pre[i][0] = 2;
            }

            pre[i][1] = diff;
            ans = Math.max(ans, pre[i][0]);
        }

        if (ans == n) {
            return n;
        }

        ans++;

        suf[n - 1][0] = 1;

        for (int i = n - 2; i >= 0; i--) {
            int diff = nums[i + 1] - nums[i];

            if (i < n - 2 && suf[i + 1][1] == diff) {
                suf[i][0] = suf[i + 1][0] + 1;
            } else {
                suf[i][0] = 2;
            }

            suf[i][1] = diff;
        }

        for (int i = 1; i < n - 1; i++) {
            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 != 0) {
                continue;
            }

            diff /= 2;

            if (pre[i - 1][1] == diff) {
                ans = Math.max(ans, pre[i - 1][0] + 2);
            }

            if (suf[i + 1][1] == diff) {
                ans = Math.max(ans, suf[i + 1][0] + 2);
            }

            if (pre[i - 1][1] == diff &&
                suf[i + 1][1] == diff) {

                ans = Math.max(ans,
                    pre[i - 1][0] + suf[i + 1][0] + 1);
            }
        }

        return ans;
    }
}
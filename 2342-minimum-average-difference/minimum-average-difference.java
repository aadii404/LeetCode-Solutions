class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long[] pre = new long[n];
        pre[0] = nums[0];
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] + nums[i];
        }

        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            long diff = 0;
            if (i == n - 1) {
                diff = Math.abs((pre[i] / (i + 1)) - ((pre[n - 1] - pre[i])));
            } else {
                diff = Math.abs((pre[i] / (i + 1)) - ((pre[n - 1] - pre[i]) / (n - i - 1)));
            }

            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }

        return ans;
    }
}
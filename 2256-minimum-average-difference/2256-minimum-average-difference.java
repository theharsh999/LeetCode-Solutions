class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum = 0;
        long totalSum = 0;
        long minAvg = Integer.MAX_VALUE;
        int minIdx = -1;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        for (int i = 0; i < n; i++) {
            leftSum += nums[i];
            long leftAvg = leftSum/(i+1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minAvg) {
                minAvg = diff;
                minIdx = i;
            }
        }
        return minIdx;
    }
}
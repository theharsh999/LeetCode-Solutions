class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long leftSum[] = new long[n];
        long totalSum = 0;
        long minAvg = Integer.MAX_VALUE;
        int minIdx = -1;

        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
            leftSum[i] = totalSum;
        }

        for (int i = 0; i < n; i++) {
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - leftSum[i]) / (n - i - 1);
            }
            long leftAvg = leftSum[i] / (i + 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minAvg) {
                minAvg = diff;
                minIdx = i;
            }
        }
        return minIdx;
    }
}
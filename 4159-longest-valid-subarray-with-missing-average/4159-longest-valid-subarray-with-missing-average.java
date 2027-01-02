class Solution {
    public int longestValidSubarray(int[] nums) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            long sum = 0;
            Set<Long> seen = new HashSet<>();
            for (int j = i; j < n; j++) {
                long val = nums[j];
                sum += val;
                seen.add(val);
                int len = j - i + 1;
                if (sum % len == 0) {
                    long avg = sum / len;
                    if (!seen.contains(avg)) {
                        ans = Math.max(ans, len);
                    }
                }
            }
        }
        return ans;
    }
}
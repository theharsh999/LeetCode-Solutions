class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;

        for(int i=0; i<nums.length; i++){
            int mx = nums[i];
            int mn = nums[i];
            for(int j=i; j<nums.length; j++){
                mx = Math.max(nums[j], mx);
                mn = Math.min(nums[j], mn);
                ans += (long)mx - mn;
            }
        }
        return ans;
    }
}
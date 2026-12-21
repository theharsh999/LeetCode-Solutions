class Solution {
    public int countSubarrays(int[] nums) {
        int count = 0;
        Map<Integer, Integer> lastIndex = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int x = nums[i];
            if(lastIndex.containsKey(x)){
                count++;
            }
            lastIndex.put(x,i);
        }
        return count;
    }
}
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[] = new boolean[101];
        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i < bulbs.size(); i++) {
            arr[bulbs.get(i)] = !arr[bulbs.get(i)];
        }

        for (int i = 0; i < 101; i++) {
            if (arr[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}
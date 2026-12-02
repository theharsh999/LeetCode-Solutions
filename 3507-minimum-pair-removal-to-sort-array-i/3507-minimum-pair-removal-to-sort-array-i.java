class Solution {
    public int minimumPairRemoval(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for (int num : nums) {
            arr.add(num);
        }

        int op = 0;
        while (true) {
            boolean sorted = true;
            for (int i = 1; i < arr.size(); i++) {
                if (arr.get(i) < arr.get(i - 1)) {
                    sorted = false;
                    break;
                }
            }

            if (sorted)
                break;

            int minSum = Integer.MAX_VALUE;
            int index = 0;

            for (int i = 0; i < arr.size() - 1; i++) {
                int sum = arr.get(i) + arr.get(i + 1);

                if (sum < minSum) {
                    minSum = sum;
                    index = i;
                }
            }
            arr.set(index, minSum);
            arr.remove(index + 1);
            op++;
        }
        return op;
    }
}
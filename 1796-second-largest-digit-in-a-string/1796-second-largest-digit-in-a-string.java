class Solution {
    public int secondHighest(String s) {
        int first = -1;
        int second = -1;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch >= '0' && ch <= '9') {
                int num = ch - '0';
                if (first == -1 || first < num) {
                    second = first;
                    first = num;
                } else if (second < num && first > num) {
                    second = num;
                }
            }
        }
        return second;
    }
}
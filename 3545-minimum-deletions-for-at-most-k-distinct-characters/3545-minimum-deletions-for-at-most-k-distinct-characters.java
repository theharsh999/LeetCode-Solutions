class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        int totalChars = 0;
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                totalChars++;
            }
        }
        if(totalChars <= k) return 0;
        Arrays.sort(freq);
        int op = 0;
        int i = 0;
        while (totalChars > k) {
            if (freq[i] != 0) {
                op += freq[i];
                totalChars--;
            }
            i++;
        }
        return op;
    }
}
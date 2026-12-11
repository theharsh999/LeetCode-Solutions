class Solution {
    public char findTheDifference(String s, String t) {
        char res = 0;

        for(int i=0; i<s.length(); i++){
            res ^= s.charAt(i);
            res ^= t.charAt(i);
        }
        res ^= t.charAt(s.length());
        return res;
    }
}
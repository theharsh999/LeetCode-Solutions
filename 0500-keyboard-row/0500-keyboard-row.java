class Solution {
    public String[] findWords(String[] words) {
        int keys[] = { 1, 2, 2, 1, 0, 1, 1, 1, 0, 1, 1, 1, 2, 2, 0, 0, 0, 0, 1, 0, 0, 2, 0, 2, 0, 2 };
        List<String> ans = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            String str = words[i];
            int rowNo = keys[Character.toLowerCase(str.charAt(0)) - 'a'];
            boolean isValid = true;
            for (int j = 1; j < str.length(); j++) {
                if (keys[Character.toLowerCase(str.charAt(j)) - 'a'] != rowNo) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                ans.add(str);
            }
        }

        String res[] = new String[ans.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = ans.get(i);
        }
        return res;
    }
}
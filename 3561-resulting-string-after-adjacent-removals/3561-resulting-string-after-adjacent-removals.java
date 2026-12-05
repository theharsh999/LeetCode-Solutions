class Solution {
    public String resultingString(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!stk.isEmpty()) {
                if (Math.min(Math.abs(ch - stk.peek()), 26 - Math.abs(ch - stk.peek())) == 1) {
                    stk.pop();
                    continue;
                }
            }
            stk.push(ch);
        }

        for (char ch : stk) {
            sb.append(ch);
        }
        return sb.reverse().toString();
    }
}
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        sb.append(words[0]);
        int idx = 1;

        while(sb.length() < s.length()){
            if(!s.startsWith(sb.toString())){
                return false;
            }
            if(idx < words.length){
                sb.append(words[idx++]);
            }else{
                return false;
            }
        }
        return sb.toString().equals(s);
    }
}
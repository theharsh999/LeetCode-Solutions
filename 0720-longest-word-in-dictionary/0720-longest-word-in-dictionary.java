class Solution {
    public String longestWord(String[] words) {
        for (int i = 0; i < words.length; i++) {
            insert(words[i]);
        }
        longestString(root, new StringBuilder());
        return ans;
    }

    public String ans = "";

    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
    }

    public Node root = new Node();

    public void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    public void longestString(Node root, StringBuilder temp) {
        if (root == null) {
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].eow) {
                temp.append((char) (i + 'a'));
                if (temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                longestString(root.children[i], temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }

}
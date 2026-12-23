class WordDictionary {

    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
    }

    public Node root = new Node();

    public WordDictionary() {

    }

    public void addWord(String word) {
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

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int idx, Node curr) {
        if (idx == word.length()) {
            return curr.eow;
        }

        char ch = word.charAt(idx);

        if (ch == '.') {
            for (int i = 0; i < 26; i++) {
                if (curr.children[i] != null) {
                    if (dfs(word, idx + 1, curr.children[i])) {
                        return true;
                    }
                }
            }
            return false;
        } else {
            int index = ch - 'a';
            if (curr.children[index] == null) {
                return false;
            }
            return dfs(word, idx + 1, curr.children[index]);
        }
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */
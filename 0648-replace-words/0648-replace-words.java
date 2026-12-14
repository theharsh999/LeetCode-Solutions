class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        String words[] = sentence.split(" ");
        for (int i = 0; i < dictionary.size(); i++) {
            insert(dictionary.get(i));
        }
        replace(words);
        return String.join(" ", words);
    }

    class Node {
        Node children[] = new Node[26];
        boolean eow = false;
    }

    public Node root = new Node();

    void insert(String word) {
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

    String search(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return word;
            }
            curr = curr.children[idx];
            if (curr.eow) {
                return word.substring(0, i + 1);
            }
        }
        return word;
    }

    void replace(String words[]) {
        for (int i = 0; i < words.length; i++) {
            words[i] = search(words[i]);
        }
    }
}
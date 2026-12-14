class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        String words[] = sentence.split(" ");
        dictionary.sort((a, b) -> a.length() - b.length());

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < dictionary.size(); j++) {
                if (words[i].startsWith(dictionary.get(j))) {
                    words[i] = dictionary.get(j);
                    break;
                }
            }
        }
        return String.join(" ", words);
    }
}
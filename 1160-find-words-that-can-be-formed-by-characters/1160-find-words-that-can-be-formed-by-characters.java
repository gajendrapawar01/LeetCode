class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] charCounts = new int[26];
        for (int i = 0; i < chars.length(); i++) {
            charCounts[chars.charAt(i) - 'a']++;
        }

        int totalLength = 0;
        for (String word : words) {
            if (word.length() > chars.length()) {
                continue;
            }
            if (canForm(word, charCounts)) {
                totalLength += word.length();
            }
        }

        return totalLength;
    }

    private boolean canForm(String word, int[] charCounts) {
        int[] counts = new int[26];
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            counts[idx]++;
            if (counts[idx] > charCounts[idx]) {
                return false;
            }
        }
        return true;
    }
}
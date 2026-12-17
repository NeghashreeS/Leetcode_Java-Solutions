
class Solution {
    public String mergeAlternately(String word1, String word2) {

        int i = 0;
        int j = 0;
        int index = 0;

        char[] newstring = new char[word1.length() + word2.length()];

        while (i < word1.length() || j < word2.length()) {

            if (i < word1.length()) {
                newstring[index++] = word1.charAt(i++);
            }

            if (j < word2.length()) {
                newstring[index++] = word2.charAt(j++);
            }
        }

        return new String(newstring);
    }
}

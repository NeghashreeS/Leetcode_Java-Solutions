class Solution {
    public int compress(char[] chars) {
        int index = 0;

        for (int i = 0; i < chars.length; i++) {
            char r = chars[i];
            int count = 0;

            for (int j = i; j < chars.length; j++) {
                if (chars[j] == r) {
                    count++;
                } else {
                    break;
                }
            }

            i = i + count - 1;

            chars[index++] = r;

            if (count > 1) {

            String s = count + "";
            for (int k = 0; k < s.length(); k++) {
            chars[index++] = s.charAt(k);
         }
           }
        }

        return index;
    }
}
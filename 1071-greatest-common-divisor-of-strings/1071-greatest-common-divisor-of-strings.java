
class Solution {
    public String gcdOfStrings(String str1, String str2) {

        int n = str1.length();
        int m = str2.length();
        for (int i = 0; i < n + m; i++) {

            char a = (i < n) ? str1.charAt(i) : str2.charAt(i - n);

            char b = (i < m) ? str2.charAt(i) : str1.charAt(i - m);

            if (a != b) {
                return "";
            }
        }
        int a = n;
        int b = m;

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        char[] result = new char[a];

        for (int i = 0; i < a; i++) {
            result[i] = str1.charAt(i);
        }

        return new String(result);
    }
}

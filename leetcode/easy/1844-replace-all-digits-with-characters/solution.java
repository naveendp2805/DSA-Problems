class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder res = new StringBuilder();

        for(int i=0; i<n; i++) {
            char ch = s.charAt(i);

            if((i & 1) == 1) {
                res.append((char) (s.charAt(i-1) + (ch - '0')));
            } else {
                res.append(ch);
            }
        }

        return res.toString();
    }
}
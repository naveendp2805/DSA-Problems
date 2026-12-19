class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length(), i = 0;

        for(String word : words) {
            if(!s.startsWith(word, i)) {
                return false;
            }

            i += word.length();

            if(i == n) {
                return true;
            }
        }

        return false;
    }
}
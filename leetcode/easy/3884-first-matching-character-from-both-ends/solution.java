class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length(), mid = n / 2;

        for(int i=0; i<=mid; i++)
        {
            if(s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }

        return -1;
    }
}
class Solution {
    public int numberOfSubstrings(String s) {
        int[] freq = new int[3];
        int n = s.length();
        int i = 0, c = 0;

        for(int j=0; j<n; j++) {
            freq[s.charAt(j) - 'a']++;

            while(freq[0] > 0 && freq[1] > 0 && freq[2] > 0) {
                c += n - j;
                freq[s.charAt(i++) - 'a']--;
            }
        }

        return c;
    }
}
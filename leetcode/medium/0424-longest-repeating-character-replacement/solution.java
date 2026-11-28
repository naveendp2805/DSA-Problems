class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        int max = 0, i = 0;
        int res = 0;

        for(int j=0; j<n; j++) {

            int currIdx = s.charAt(j) - 'A';
            freq[currIdx]++;

            max = Math.max(max, freq[currIdx]);

            while((j - i +1) - max > k) {
                freq[s.charAt(i++) - 'A']--;
            }

            res = Math.max(res, j - i + 1);
        }

        return res;
    }
}
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int fq : freq) {
            if(fq > 0) pq.offer(fq);
        }

        int count = 0;
        while(pq.size() > k) {
            count += pq.poll();
        }

        return count;
    }
}

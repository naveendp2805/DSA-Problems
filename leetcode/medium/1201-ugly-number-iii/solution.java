class Solution {
    public int nthUglyNumber(int n, int A, int B, int C) {
        long a = A, b = B, c = C;
        long ab = lcm(a, b), bc = lcm(b, c), ac = lcm(a, c), abc = lcm(ab, c);
        long l = 0, h = 2000000000L;

        while(l < h) {
            long mid = l + (h - l) / 2;

            long count = mid/a + mid/b + mid/c - (mid/ab + mid/bc + mid/ac) + mid/abc;

            if(count >= n) h = mid;
            else l = mid + 1;
        }

        return (int) l;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b); 
    }
}

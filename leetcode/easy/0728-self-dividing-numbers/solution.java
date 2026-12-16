class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res = new ArrayList<>();

        for(int i=left; i<=right; i++) {
            if(isSelfDivide(i)) {
                res.add(i);
            }
        }

        return res;
    }

    private boolean isSelfDivide(int n) {
        List<Integer> digits = new ArrayList<>();
        int num = n;

        while(num != 0) {
            digits.add(num % 10);
            num /= 10;
        }

        for(int digit : digits) {
            if(digit == 0 || n % digit != 0) {
                return false;
            } 
        }

        return true;
    }
}
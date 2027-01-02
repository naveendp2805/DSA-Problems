class Solution {
    public String getHappyString(int n, int k) {
        List<String> res = new ArrayList<>();

        backtrack(n, new StringBuilder(), res);

        return res.size() < k ? "" : res.get(k-1);
    }

    private void backtrack(int n, StringBuilder curr, List<String> res) {

        if(curr.length() == n) {
            res.add(curr.toString());
            return;
        }

        for(char ch = 'a'; ch <= 'c'; ch++) {

            if(curr.length() > 0 && curr.charAt(curr.length() - 1) == ch) {
                continue;
            }

            curr.append(ch);

            backtrack(n, curr, res);

            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
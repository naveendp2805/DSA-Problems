class Solution {
    public String decodeString(String s) {
        StringBuilder res = new StringBuilder();

        Stack<StringBuilder> strStack = new Stack<>();
        Stack<Integer> numStack = new Stack<>();

        int n = 0;

        for(char ch : s.toCharArray()) {

            if(Character.isDigit(ch)) {
                n = n * 10 + (ch - '0');
            } else if(ch == '[') {
                strStack.push(res);
                numStack.push(n);

                n = 0;
                res = new StringBuilder();
            } else if(ch == ']') {
                int count = numStack.pop();
                StringBuilder temp = strStack.pop();

                while(count-- > 0) {
                    temp.append(res);
                }

                res = temp;
            } else {
                res.append(ch);
            }
        }

        return res.toString();
    }
}
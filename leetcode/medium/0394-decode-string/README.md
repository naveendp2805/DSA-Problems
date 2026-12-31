# Q3. Decode String

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an encoded string, return its decoded string.

The encoding rule is: `k[encoded_string]`, where the `encoded_string` inside the square brackets is being repeated exactly `k` times. Note that `k` is guaranteed to be a positive integer.

You may assume that the input string is always valid; there are no extra white spaces, square brackets are well-formed, etc. Furthermore, you may assume that the original data does not contain any digits and that digits are only for those repeat numbers, `k`. For example, there will not be input like `3a` or `2[4]`.

The test cases are generated so that the length of the output will never exceed `105`.

 

Original
Java
 **Example 1:** 

```
Input: s = "3[a]2[bc]"
Output: "aaabcbc"

```

 **Example 2:** 

```
Input: s = "3[a2[c]]"
Output: "accaccacc"

```

 **Example 3:** 

```
Input: s = "2[abc]3[cd]ef"
Output: "abcabccdcdcdef"

```

 

 **Constraints:** 

- `1 <= s.length <= 30`
- `s` consists of lowercase English letters, digits, and square brackets `'[]'`.
- `s` is guaranteed to be **a valid** input.
- All the integers in `s` are in the range `[1, 300]`.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 91.92%)  
**Memory:** 43.3 MB (beats 32.33%)  
**Submitted:** 2026-12-31T07:06:56.164Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/decode-string/)
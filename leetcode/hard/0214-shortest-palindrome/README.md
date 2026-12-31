# Q1. Shortest Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

You are given a string `s`. You can convert `s` to a palindrome by adding characters in front of it.

Return *the shortest palindrome you can find by performing this transformation*.

 

Original
Java
 **Example 1:** 

```
Input: s = "aacecaaa"
Output: "aaacecaaa"

```

 **Example 2:** 

```
Input: s = "abcd"
Output: "dcbabcd"

```

 

 **Constraints:** 

- `0 <= s.length <= 5 * 104`
- `s` consists of lowercase English letters only.

## Solution

**Language:** Java  
**Runtime:** 8 ms (beats 66.83%)  
**Memory:** 46.5 MB (beats 33.87%)  
**Submitted:** 2026-12-31T06:17:17.566Z  

```java
class Solution {
    public String shortestPalindrome(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String combined = s + "#" + rev;

        int n = combined.length();
        int[] lps = new int[n];

        int len = 0, i = 1;

        while(i < n) {

            if(combined.charAt(i) == combined.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else if(len > 0) {
                len = lps[len - 1];
            } else {
                lps[i] = 0;
                i++;
            }
        }

        int pallindromicLength = lps[n-1];

        return rev.substring(0, s.length() - pallindromicLength) + s;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/shortest-palindrome/)
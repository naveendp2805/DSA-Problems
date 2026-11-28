# Q3. Longest Repeating Character Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` and an integer `k`. You can choose any character of the string and change it to any other uppercase English character. You can perform this operation at most `k` times.

Return  *the length of the longest substring containing the same letter you can get after performing the above operations*.

 

Original
Java
 **Example 1:** 

```
Input: s = "ABAB", k = 2
Output: 4
Explanation: Replace the two 'A's with two 'B's or vice versa.

```

 **Example 2:** 

```
Input: s = "AABABBA", k = 1
Output: 4
Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
The substring "BBBB" has the longest repeating letters, which is 4.
There may exists other ways to achieve this answer too.
```

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists of only uppercase English letters.
- 0 <= k <= s.length

## Solution

**Language:** Java  
**Runtime:** 6 ms (beats 99.19%)  
**Memory:** 45.5 MB (beats 93.52%)  
**Submitted:** 2026-11-28T16:41:02.918Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/longest-repeating-character-replacement/)
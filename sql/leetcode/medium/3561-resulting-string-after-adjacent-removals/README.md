# Resulting String After Adjacent Removals

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a string `s` consisting of lowercase English letters.

You  **must**  repeatedly perform the following operation while the string `s` has  **at least**  two  **consecutive** characters:

- Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in either order (e.g., 'a' and 'b', or 'b' and 'a').
- Shift the remaining characters to the left to fill the gap.

Return the resulting string after no more operations can be performed.

 **Note:**  Consider the alphabet as circular, thus `'a'` and `'z'` are consecutive.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "abc"

 **Output:**  "c"

 **Explanation:** 

- Remove "ab" from the string, leaving "c" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "c".

 **Example 2:** 

 **Input:**  s = "adcb"

 **Output:**  ""

 **Explanation:** 

- Remove "dc" from the string, leaving "ab" as the remaining string.
- Remove "ab" from the string, leaving "" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "".

 **Example 3:** 

 **Input:**  s = "zadb"

 **Output:**  "db"

 **Explanation:** 

- Remove "za" from the string, leaving "db" as the remaining string.
- No further operations are possible. Thus, the resulting string after all possible removals is "db".

 

 **Constraints:** 

- 1 <= s.length <= 105
- s consists only of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 79 ms (beats 91.74%)  
**Memory:** 47.4 MB (beats 86.24%)  
**Submitted:** 2026-12-05T06:23:51.691Z  

```java
class Solution {
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder stack = new StringBuilder();

        for(int i=0; i<n; i++) {

            char ch = s.charAt(i);

            if(stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);

                int diff = Math.abs(ch - top);

                if(diff == 1 || diff == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(ch);
        }

        return stack.toString();
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)
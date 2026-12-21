# Check if an Original String Exists Given Two Encoded Strings

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

An original string, consisting of lowercase English letters, can be encoded by the following steps:

- Arbitrarily **split** it into a **sequence** of some number of **non-empty** substrings.
- Arbitrarily choose some elements (possibly none) of the sequence, and **replace** each with **its length** (as a numeric string).
- **Concatenate** the sequence as the encoded string.

For example, **one way** to encode an original string `"abcdefghijklmnop"` might be:

- Split it as a sequence: `["ab", "cdefghijklmn", "o", "p"]`.
- Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes `["ab", "12", "1", "p"]`.
- Concatenate the elements of the sequence to get the encoded string: `"ab121p"`.

Given two encoded strings `s1` and `s2`, consisting of lowercase English letters and digits `1-9` (inclusive), return `true` *if there exists an original string that could be encoded as **both*** `s1` *and* `s2` *. Otherwise, return* `false`.

 **Note** : The test cases are generated such that the number of consecutive digits in `s1` and `s2` does not exceed `3`.

 

Original
Java
 **Example 1:** 

```
Input: s1 = "internationalization", s2 = "i18n"
Output: true
Explanation: It is possible that "internationalization" was the original string.
- "internationalization" 
  -> Split: ["internationalization"]
  -> Do not replace any element
  -> Concatenate: "internationalization", which is s1.
- "internationalization"
  -> Split: ["i", "nternationalizatio", "n"]
  -> Replace: ["i", "18", "n"]
  -> Concatenate: "i18n", which is s2

```

 **Example 2:** 

```
Input: s1 = "l123e", s2 = "44"
Output: true
Explanation: It is possible that "leetcode" was the original string.
- "leetcode" 
  -> Split: ["l", "e", "et", "cod", "e"]
  -> Replace: ["l", "1", "2", "3", "e"]
  -> Concatenate: "l123e", which is s1.
- "leetcode" 
  -> Split: ["leet", "code"]
  -> Replace: ["4", "4"]
  -> Concatenate: "44", which is s2.

```

 **Example 3:** 

```
Input: s1 = "a5b", s2 = "c5b"
Output: false
Explanation: It is impossible.
- The original string encoded as s1 must start with the letter 'a'.
- The original string encoded as s2 must start with the letter 'c'.

```

 

 **Constraints:** 

- `1 <= s1.length, s2.length <= 40`
- `s1` and `s2` consist of digits `1-9` (inclusive), and lowercase English letters only.
- The number of consecutive digits in `s1` and `s2` does not exceed `3`.

## Solution

**Language:** Java  
**Runtime:** 318 ms (beats 17.86%)  
**Memory:** 69.4 MB (beats 82.14%)  
**Submitted:** 2026-12-21T04:25:47.934Z  

```java
import java.util.*;

class Solution {
    private String s1, s2;
    private int m, n;
    private Set<String> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.m = s1.length();
        this.n = s2.length();
        this.memo = new HashSet<>();

        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == m && j == n) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (memo.contains(key)) {
            return false;
        }

        if (i < m && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, m); k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < n && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < Math.min(j + 3, n); k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0 && j < n && Character.isLetter(s2.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff < 0 && i < m && Character.isLetter(s1.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff == 0 && i < m && j < n) {
            if (Character.isLetter(s1.charAt(i)) &&
                Character.isLetter(s2.charAt(j)) &&
                s1.charAt(i) == s2.charAt(j)) {

                if (dfs(i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        memo.add(key);
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)
# Q2. Find the Pivot Integer

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive integer `n`, find the  **pivot integer**  `x` such that:

- The sum of all elements between 1 and x inclusively equals the sum of all elements between x and n inclusively.

Return  *the pivot integer* `x`. If no such integer exists, return `-1`. It is guaranteed that there will be at most one pivot index for the given input.

 

Original
Java
 **Example 1:** 

```
Input: n = 8
Output: 6
Explanation: 6 is the pivot integer since: 1 + 2 + 3 + 4 + 5 + 6 = 6 + 7 + 8 = 21.

```

 **Example 2:** 

```
Input: n = 1
Output: 1
Explanation: 1 is the pivot integer since: 1 = 1.

```

 **Example 3:** 

```
Input: n = 4
Output: -1
Explanation: It can be proved that no such integer exist.

```

 

 **Constraints:** 

- 1 <= n <= 1000

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 95.25%)  
**Memory:** 41.7 MB (beats 75.34%)  
**Submitted:** 2026-12-06T05:56:17.015Z  

```java
class Solution {
    public int pivotInteger(int n) {
        int prefix = 0, suffix = n * (n + 1) / 2;

        for(int i=1; i<=n; i++) {
            prefix += i;

            if(prefix == suffix) {
                return i;
            }

            suffix -= i;
        }

        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-pivot-integer/)
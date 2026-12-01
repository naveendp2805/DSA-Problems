# Ugly Number II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

An  **ugly number**  is a positive integer whose prime factors are limited to `2`, `3`, and `5`.

Given an integer `n`, return  *the*  `nth`  ***ugly number** *.

 

Original
Java
 **Example 1:** 

```
Input: n = 10
Output: 12
Explanation: [1, 2, 3, 4, 5, 6, 8, 9, 10, 12] is the sequence of the first 10 ugly numbers.

```

 **Example 2:** 

```
Input: n = 1
Output: 1
Explanation: 1 has no prime factors, therefore all of its prime factors are limited to 2, 3, and 5.

```

 

 **Constraints:** 

- 1 <= n <= 1690

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 35.56%)  
**Memory:** 43 MB (beats 63.56%)  
**Submitted:** 2026-12-01T05:49:30.539Z  

```java
class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;

        int p2 = 0, p3 = 0, p5 = 0;

        for(int i=1; i<n; i++) {

            int a = dp[p2] * 2;
            int b = dp[p3] * 3;
            int c = dp[p5] * 5;

            int min = Math.min(a, Math.min(b, c));

            dp[i] = min;

            if(min == a) p2++;
            if(min == b) p3++;
            if(min == c) p5++;
        }

        return dp[n-1];
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/ugly-number-ii/)
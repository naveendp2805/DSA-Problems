# Q3. Self Dividing Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **self-dividing number** is a number that is divisible by every digit it contains.

- For example, `128` is **a self-dividing number** because `128 % 1 == 0`, `128 % 2 == 0`, and `128 % 8 == 0`.

A **self-dividing number** is not allowed to contain the digit zero.

Given two integers `left` and `right`, return *a list of all the **self-dividing numbers** in the range* `[left, right]` (both **inclusive**).

 

Original
Java
 **Example 1:** 

```
Input: left = 1, right = 22
Output: [1,2,3,4,5,6,7,8,9,11,12,15,22]

```

 **Example 2:** 

```
Input: left = 47, right = 85
Output: [48,55,66,77]

```

 

 **Constraints:** 

- `1 <= left <= right <= 104`

## Solution

**Language:** Java  
**Runtime:** 5 ms (beats 4.59%)  
**Memory:** 45.4 MB (beats 5.13%)  
**Submitted:** 2026-12-16T05:01:55.384Z  

```java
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
```

---

[View on LeetCode](https://leetcode.com/problems/self-dividing-numbers/)
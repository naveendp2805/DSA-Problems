# Longest Non-Decreasing Subarray After Replacing at Most One Element

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You are allowed to replace **at most** one element in the array with any other integer value of your choice.

Return the length of the **longest non-decreasing subarray** that can be obtained after performing at most one replacement.

An array is said to be **non-decreasing** if each element is greater than or equal to its previous one (if it exists).

 

Original
Java
 **Example 1:** 

 **Input:** nums = [1,2,3,1,2]

 **Output:** 4

 **Explanation:** 

Replacing `nums[3] = 1` with 3 gives the array [1, 2, 3, 3, 2].

The longest non-decreasing subarray is [1, 2, 3, 3], which has a length of 4.

 **Example 2:** 

 **Input:** nums = [2,2,2,2,2]

 **Output:** 5

 **Explanation:** 

All elements in `nums` are equal, so it is already non-decreasing and the entire `nums` forms a subarray of length 5.

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-109 <= nums[i] <= 109`​​​​​​​

## Solution

**Language:** Java  
**Runtime:** 9 ms (beats 93.29%)  
**Memory:** 123.1 MB (beats 13.41%)  
**Submitted:** 2026-12-16T04:43:10.472Z  

```java
class Solution {
    public int longestSubarray(int[] nums) {
        int ans = 1, prevKeep = 0, keep = 1, changed = 1;

        for (int i = 1; i < nums.length; i++) {
            boolean ordered = nums[i] >= nums[i - 1];
            int nextChanged = ordered ? changed + 1 : 2;

            if (i >= 2 && nums[i] >= nums[i - 2]) {
                nextChanged = Math.max(nextChanged, prevKeep + 2);
            }

            ans = Math.max(ans, Math.max(keep + 1, nextChanged));
            prevKeep = keep;
            keep = ordered ? keep + 1 : 1;
            changed = nextChanged;
        }

        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)
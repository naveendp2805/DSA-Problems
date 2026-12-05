# Q3. Consecutive Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Table: `Logs`

```
+-------------+---------+
| Column Name | Type    |
+-------------+---------+
| id          | int     |
| num         | varchar |
+-------------+---------+
In SQL, id is the primary key for this table.
id is an autoincrement column starting from 1.

```

 

Find all numbers that appear at least three times consecutively.

Return the result table in  **any order**.

The result format is in the following example.

 

 **Example 1:** 

```
Input: 
Logs table:
+----+-----+
| id | num |
+----+-----+
| 1  | 1   |
| 2  | 1   |
| 3  | 1   |
| 4  | 2   |
| 5  | 1   |
| 6  | 2   |
| 7  | 2   |
+----+-----+
Output: 
+-----------------+
| ConsecutiveNums |
+-----------------+
| 1               |
+-----------------+
Explanation: 1 is the only number that appears consecutively for at least three times.

```

## Solution

**Language:** SQL  
**Runtime:** 448 ms (beats 97.43%)  
**Memory:** 0B (beats 100.00%)  
**Submitted:** 2026-12-05T06:36:17.078Z  

```sql
# Write your MySQL query statement below
SELECT DISTINCT num AS 'ConsecutiveNums'
FROM (
    SELECT
        num,
        LAG(num, 1) OVER(ORDER BY id) AS prev,
        LEAD(num, 1) OVER(ORDER BY id) AS next
    FROM Logs
) AS t
WHERE num = prev AND num = next;
```

---

[View on LeetCode](https://leetcode.com/problems/consecutive-numbers/)
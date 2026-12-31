# Find Center of Star Graph

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

There is an undirected **star** graph consisting of `n` nodes labeled from `1` to `n`. A star graph is a graph where there is one **center** node and **exactly** `n - 1` edges that connect the center node with every other node.

You are given a 2D integer array `edges` where each `edges[i] = [ui, vi]` indicates that there is an edge between the nodes `ui` and `vi`. Return the center of the given star graph.

 

Original
Java
 **Example 1:** 

```
Input: edges = [[1,2],[2,3],[4,2]]
Output: 2
Explanation: As shown in the figure above, node 2 is connected to every other node, so 2 is the center.

```

 **Example 2:** 

```
Input: edges = [[1,2],[5,1],[1,3],[1,4]]
Output: 1

```

 

 **Constraints:** 

- `3 <= n <= 105`
- `edges.length == n - 1`
- `edges[i].length == 2`
- `1 <= ui, vi <= n`
- `ui != vi`
- The given `edges` represent a valid star graph.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 23.74%)  
**Memory:** 107.6 MB (beats 99.72%)  
**Submitted:** 2026-12-31T05:55:53.325Z  

```java
class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length + 1;
        int[] connections = new int[n + 1];

        for(int[] edge : edges) {
            connections[edge[0]]++;
            connections[edge[1]]++;
        }

        int center = 0, maxCount = 0;
        for(int i=1; i<=n; i++) {
            if(connections[i] > maxCount) {
                maxCount = connections[i];
                center = i;
            }
        }

        return center;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-center-of-star-graph/)
# Sort Items by Groups Respecting Dependencies

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

There are `n` items each belonging to zero or one of `m` groups where `group[i]` is the group that the `i`-th item belongs to and it's equal to `-1` if the `i`-th item belongs to no group. The items and the groups are zero indexed. A group can have no item belonging to it.

Return a sorted list of the items such that:

- The items that belong to the same group are next to each other in the sorted list.
- There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).

Return any solution if there is more than one solution and return an  **empty list**  if there is no solution.

 

Original
Java
 **Example 1:** 

```
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
Output: [6,3,4,1,5,2,0,7]

```

 **Example 2:** 

```
Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
Output: []
Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.

```

 

 **Constraints:** 

- 1 <= m <= n <= 3 * 104
- group.length == beforeItems.length == n
- -1 <= group[i] <= m - 1
- 0 <= beforeItems[i].length <= n - 1
- 0 <= beforeItems[i][j] <= n - 1
- i != beforeItems[i][j]
- beforeItems[i] does not contain duplicates elements.

## Solution

**Language:** Java  
**Runtime:** 28 ms (beats 86.45%)  
**Memory:** 69.6 MB (beats 66.67%)  
**Submitted:** 2026-12-03T05:09:46.058Z  

```java
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to -1 items
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < totalGroups; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[totalGroups];

        // Step 3: Build dependency graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                if (group[prev] == group[i]) {

                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;

                } else {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Store items belonging to each group
        List<List<Integer>> groupItems = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groupItems.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groupItems.get(group[i]).add(i);
        }

        // Step 5: Topological sort of groups
        List<Integer> allGroups = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            allGroups.add(i);
        }

        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree, allGroups);

        if (sortedGroups.size() != totalGroups) {
            return new int[0];
        }

        // Step 6: Sort items inside each group
        List<Integer> answer = new ArrayList<>();

        for (int g : sortedGroups) {

            List<Integer> sortedItems =
                topoSort(itemGraph, itemIndegree, groupItems.get(g));

            if (sortedItems.size() != groupItems.get(g).size()) {
                return new int[0];
            }

            answer.addAll(sortedItems);
        }

        // Step 7: Convert ArrayList to int[]
        int[] result = new int[n];

        for (int i = 0; i < n; i++) {
            result[i] = answer.get(i);
        }

        return result;
    }

    // Kahn's BFS Topological Sort
    private List<Integer> topoSort(
        List<List<Integer>> graph,
        int[] indegree,
        List<Integer> nodes) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int node : nodes) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        while (!queue.isEmpty()) {

            int current = queue.poll();
            result.add(current);

            for (int next : graph.get(current)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        if (result.size() != nodes.size()) {
            return new ArrayList<>();
        }

        return result;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/)
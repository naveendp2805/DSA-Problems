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

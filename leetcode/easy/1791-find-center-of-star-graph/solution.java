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
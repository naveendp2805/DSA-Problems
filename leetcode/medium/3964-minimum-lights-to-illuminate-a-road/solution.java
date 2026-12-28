class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        int[] diff = new int[n+1];
        for(int i=0; i<n; i++) {
            if(lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n-1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int[] coverage = new int[n];
        int sum = 0;

        for(int i=0; i<n; i++) {
            sum += diff[i];
            coverage[i] = sum;
        }

        int count = 0, i = 0;
        while(i < n) {
            if(coverage[i] > 0) {
                i++;
            } else {
                count++;
                i += 3;
            }
        }

        return count;
    }
}
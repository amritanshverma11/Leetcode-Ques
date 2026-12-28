class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Mark existing bulb ranges using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int l = Math.max(0, i - lights[i]);
                int r = Math.min(n - 1, i + lights[i]);
                diff[l]++;
                diff[r + 1]--;
            }
        }

        // Step 2: Greedy cover uncovered positions
        int ans = 0;
        int active = 0;
        for (int i = 0; i < n; ) {
            active += diff[i];
            if (active == 0) {
                // Place new bulb at i+1, covers i, i+1, i+2
                ans++;
                // Maintain prefix sum correctly when jumping by 3
                if (i + 1 < n) active += diff[i + 1];
                if (i + 2 < n) active += diff[i + 2];
                i += 3;
            } else {
                i++;
            }
        }

        return ans;
    }
}
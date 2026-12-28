
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n];

        // Mark coverage of existing bulbs
        for (int i = 0; i < n; i++) {
            int v = lights[i];

            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);

                diff[left]++;

                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        int active = 0;
        int uncovered = 0;
        int ans = 0;

        // Count consecutive uncovered positions
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                uncovered++;
            } else {
                ans += (uncovered + 2) / 3;
                uncovered = 0;
            }
        }

        // Handle remaining uncovered positions
        ans += (uncovered + 2) / 3;

        return ans;
    }
}


class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Initialize both arrays
        for (int i = 0; i < n; i++) {
            left[i] = 1;
            right[i] = 1;
        }

        // 1. Calculate non-decreasing subarray
        // ending at each index
        for (int i = 1; i < n; i++) {

            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // 2. Calculate non-decreasing subarray
        // starting at each index
        for (int i = n - 2; i >= 0; i--) {

            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // 3. Find maximum possible answer
        int ans = 1;

        for (int i = 0; i < n; i++) {

            int l = (i > 0) ? left[i - 1] : 0;
            int r = (i < n - 1) ? right[i + 1] : 0;

            // Can we connect both sides?
            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(l, r) + 1);

            } else {

                ans = Math.max(ans, l + r + 1);
            }
        }

        return ans;
    }
}
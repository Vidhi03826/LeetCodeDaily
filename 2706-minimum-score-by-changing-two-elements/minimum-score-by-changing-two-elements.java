
class Solution {
    public int minimizeSum(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        if (n <= 3) {
            return 0;
        }

        int ans = Integer.MAX_VALUE;

        // Change the two largest elements
        ans = Math.min(ans, nums[n - 3] - nums[0]);

        // Change the smallest and largest elements
        ans = Math.min(ans, nums[n - 2] - nums[1]);

        // Change the two smallest elements
        ans = Math.min(ans, nums[n - 1] - nums[2]);

        return ans;
    }
}

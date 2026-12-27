class Solution {
    public int numOfSubarrays(int[] arr) {

        int MOD = 1_000_000_007;

        int odd = 0;
        int even = 1;

        int sum = 0;
        int ans = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];

            if (sum % 2 == 0) {
                ans = (ans + odd) % MOD;
                even++;
            } 
            else {
                ans = (ans + even) % MOD;
                odd++;
            }
        }

        return ans;
    }
}
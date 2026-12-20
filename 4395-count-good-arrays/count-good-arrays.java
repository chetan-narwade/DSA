class Solution {

    int mod = (int) 1e9 + 7;
    int dp[][];
    int n;

    public int countGoodArrays(int[] nums) {
        this.n = nums.length;

        int max = 0;
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(nums[i], max);
        }

        dp = new int[n][max + 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        long result = 0;

        for (int i = 1; i <= nums[0]; i++) {
            result = (result + solve(1, i, nums)) % mod;
        }
        return (int) result;
    }

    public int solve(int idx, int val, int nums[]) {
        if (val == 0 || val > nums[idx-1])
        
            return 0;
        if (idx == n)
            return 1;

        if (dp[idx][val] != -1)
            return dp[idx][val];

        long result = 0;
        result = (result + solve(idx + 1, val - 1, nums)) % mod;
        result = (result + solve(idx + 1, val + 1, nums)) % mod;
        result = (result + solve(idx + 1, val, nums)) % mod;

        return dp[idx][val] = (int) result;
    }
}
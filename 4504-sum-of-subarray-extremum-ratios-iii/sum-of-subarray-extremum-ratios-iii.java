class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans = 0;
        int cnt = 1;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == nums[i - 1]) {
                cnt++;
            } else {
                ans += (long) cnt * (cnt + 1) / 2;
                cnt = 1;
            }
        }
        ans += (long) cnt * (cnt + 1) / 2;
        return ans;

    }
}
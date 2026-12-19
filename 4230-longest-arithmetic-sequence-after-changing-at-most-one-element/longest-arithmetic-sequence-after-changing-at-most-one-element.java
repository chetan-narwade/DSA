class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if (n <= 2)
            return n;

        int result = 2;
        int len = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                len++;
            } else {
                len = 2;
            }

            result = Math.max(result, len);
        }

        result = Math.min(n, result + 1);
        if (result == n)
            return n;

        for (int i = 1; i < n - 1; i++) {

            int diff = nums[i + 1] - nums[i - 1];

            if (diff % 2 != 0)
                continue;

            int newDiff = diff / 2;

            int l = 1;
            int r = 1;

            int left = i - 1;

            while (left > 0 && nums[left] - nums[left - 1] == newDiff) {
                l++;
                left--;
            }

            int right = i + 1;

            while (right < n - 1 && nums[right + 1] - nums[right] == newDiff) {
                r++;
                right++;
            }

            result = Math.max(result, l + 1 + r);
        }

        return Math.min(n, result);
    }
}
import java.util.Arrays;

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;

        long largestPairMagnitude = Math.max(
            Math.abs((long) nums[0] * nums[1]),
            Math.max(
                Math.abs((long) nums[0] * nums[n - 1]),
                Math.abs((long) nums[n - 2] * nums[n - 1])
            )
        );

        return largestPairMagnitude * 100_000L;
    }
}
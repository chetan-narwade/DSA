class Solution {
    public long minimumDifference(int[] nums) {
        int n = nums.length / 3;
        long left[] = new long[n * 3];
        long right[] = new long[n * 3];

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long sum = 0;
        for (int i = 0; i < n * 2; i++) {
            sum += nums[i];
            maxHeap.offer(nums[i]);

            if (maxHeap.size() > n) {
                sum -= maxHeap.poll();
            }
            left[i] = sum;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        sum = 0;
        for (int i = n * 3 - 1; i >= n; i--) {
            sum += nums[i];
            minHeap.offer(nums[i]);

            if (minHeap.size() > n) {
                sum -= minHeap.poll();
            }
            right[i] = sum;
        }

        long result = Long.MAX_VALUE;

        for (int i = n; i <= 2 * n; i++) {
            result = Math.min(result, left[i - 1] - right[i]);
        }

        return result;
    }
}
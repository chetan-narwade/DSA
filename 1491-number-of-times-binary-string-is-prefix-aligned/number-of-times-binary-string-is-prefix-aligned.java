class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n = flips.length;
        int max = 0;
        int count = 0;
        int result = 0;

        for (int i = 0; i < n; i++) {
            max = Math.max(max, flips[i]);
            count++;

            if (max == count) {
                result++;
            }
        }

        return result;
    }
}
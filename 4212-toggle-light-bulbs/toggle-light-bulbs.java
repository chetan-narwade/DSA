class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> nums) {
        Collections.sort(nums);
        List<Integer> result = new ArrayList<>();

        int val = nums.get(0);
        int cnt = 0;

        for (int it : nums) {
            if (val == it) {
                cnt++;
            } else {
                if (cnt % 2 == 1) {
                    result.add(val);
                }
                cnt = 1;
                val = it;
            }
        }
        if (cnt % 2 == 1) {
            result.add(val);
        }
        return result;
    }
}
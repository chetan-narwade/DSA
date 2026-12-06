class Solution {

    Map<Integer, Integer> parent = new HashMap<>();

    public int minOperations(int[] nums) {

        for (int num : nums) {
            parent.put(num, num);
        }

        int n = nums.length;

        for (int i = 0; i < n / 2; i++) {

            int a = nums[i];
            int b = nums[n - 1 - i];

            if (a != b) {
                union(a, b);
            }
        }

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(find(num));
        }

        return parent.size() - set.size();
    }

    int find(int x) {

        if (parent.get(x) != x) {
            parent.put(x, find(parent.get(x)));
        }

        return parent.get(x);
    }

    void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent.put(rootA, rootB);
        }
    }
}
class Solution {

    List<List<Integer>> result;
    int n;

    public int[][] validArrangement(int[][] pairs) {

        n = pairs.length;

        Map<Integer, ArrayList<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] nums : pairs) {

            int u = nums[0];
            int v = nums[1];

            adj.putIfAbsent(u, new ArrayList<>());

            adj.get(u).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        result = new ArrayList<>();

        dfs(start, adj);

        Collections.reverse(result);

        int[][] ans = new int[result.size()][2];

        for (int i = 0; i < result.size(); i++) {
            ans[i][0] = result.get(i).get(0);
            ans[i][1] = result.get(i).get(1);
        }

        return ans;
    }

    public void dfs(int node,Map<Integer, ArrayList<Integer>> adj) {

        ArrayList<Integer> list = adj.get(node);

        while (list != null && !list.isEmpty()) {

            int next = list.remove(list.size() - 1);

            dfs(next, adj);

            result.add(Arrays.asList(node, next));
        }
    }
}
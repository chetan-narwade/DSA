class Solution {

    List<List<Integer>> tree;
    List<List<Integer>> newTree;

    int[] last;

    public int[] findSubtreeSizes(int[] parent, String s) {
        newTree = new ArrayList<>();
        tree = new ArrayList<>();
        int n = s.length();

        for (int i = 0; i < n; i++) {
            tree.add(new ArrayList<>());
            newTree.add(new ArrayList<>());
        }

        // Build original tree
        for (int i = 1; i < n; i++) {
            tree.get(parent[i]).add(i);
        }

        last = new int[26];
        Arrays.fill(last, -1);

        dfs(0, s, parent);

        int[] result = new int[n];

        solve(0, result);

        return result;
    }

    // Build modified tree
    public void dfs(int node, String s, int[] parent) {

        int ch = s.charAt(node) - 'a';

        int old = last[ch];

        int p = (old == -1) ? parent[node] : old;

        last[ch] = node;

        if (node != 0) {
            newTree.get(p).add(node);
        }

        for (int child : tree.get(node)) {
            dfs(child, s, parent);
        }

        last[ch] = old;
    }

    // Calculate subtree sizes
    public int solve(int node, int[] result) {

        int size = 1;

        for (int child : newTree.get(node)) {
            size += solve(child, result);
        }

        return result[node] = size;
    }
}

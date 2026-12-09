
class Solution {
    int n;
    Node[] segTree;

    static class Node {
        int pre, suf, maxLen;
        char leftChar, rightChar;

        Node() {}

        Node(int pre, int suf, int maxLen,
             char leftChar, char rightChar) {
            this.pre = pre;
            this.suf = suf;
            this.maxLen = maxLen;
            this.leftChar = leftChar;
            this.rightChar = rightChar;
        }
    }

    public int[] longestRepeating(String s,
                                 String queryCharacters,
                                 int[] queryIndices) {

        n = s.length();
        segTree = new Node[4 * n];

        build(0, 0, n - 1, s);

        int k = queryIndices.length;
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            int pos = queryIndices[i];
            char ch = queryCharacters.charAt(i);

            update(0, 0, n - 1, pos, ch);

            result[i] = segTree[0].maxLen;
        }

        return result;
    }

    // Build Segment Tree
    public void build(int i, int left, int right, String s) {

        if (left == right) {
            char ch = s.charAt(left);

            segTree[i] = new Node(1, 1, 1, ch, ch);
            return;
        }

        int mid = (left + right) / 2;

        build(2 * i + 1, left, mid, s);
        build(2 * i + 2, mid + 1, right, s);

        segTree[i] = merge(
            segTree[2 * i + 1],
            segTree[2 * i + 2],
            mid - left + 1,
            right - mid
        );
    }

    // Merge two child nodes
    public Node merge(Node left, Node right,
                      int leftLen, int rightLen) {

        Node res = new Node();

        res.leftChar = left.leftChar;
        res.rightChar = right.rightChar;

        boolean same = left.rightChar == right.leftChar;

        // Prefix
        res.pre = left.pre;

        if (left.pre == leftLen && same) {
            res.pre = left.pre + right.pre;
        }

        // Suffix
        res.suf = right.suf;

        if (right.suf == rightLen && same) {
            res.suf = left.suf + right.suf;
        }

        // Maximum length
        res.maxLen = Math.max(left.maxLen, right.maxLen);

        if (same) {
            res.maxLen = Math.max(
                res.maxLen,
                left.suf + right.pre
            );
        }

        return res;
    }

    public int update(int i, int left, int right,
                      int pos, char ch) {

        if (left == right) {
            segTree[i] = new Node(1, 1, 1, ch, ch);
            return 1;
        }

        int mid = (left + right) / 2;

        if (pos <= mid) {
            update(2 * i + 1, left, mid, pos, ch);
        } else {
            update(2 * i + 2, mid + 1, right, pos, ch);
        }

        segTree[i] = merge(
            segTree[2 * i + 1],
            segTree[2 * i + 2],
            mid - left + 1,
            right - mid
        );

        return segTree[i].maxLen;
    }
}

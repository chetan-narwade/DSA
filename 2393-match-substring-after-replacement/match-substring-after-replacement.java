
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        for (char[] nums : mappings) {
            map[nums[0]][nums[1]] = true;
        }

        int left = 0;
        int right = 0;

        while (left < s.length() && right < sub.length()) {

            if (s.charAt(left) == sub.charAt(right) ||
                map[sub.charAt(right)][s.charAt(left)]) {

                left++;
                right++;
            }
            else {
                left = left - right + 1;
                right = 0;
            }
        }

        return right == sub.length();
    }
}

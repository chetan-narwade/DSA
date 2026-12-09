class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] canBe = new boolean[128][128];
        for (char[] m : mappings) canBe[m[0]][m[1]] = true;
        for (int i = 0; i + sub.length() <= s.length(); i++) {
            boolean ok = true;
            for (int k = 0; k < sub.length() && ok; k++) {
                char a = sub.charAt(k), b = s.charAt(i + k);
                if (a != b && !canBe[a][b]) ok = false;
            }
            if (ok) return true;
        }
        return false;
    }
}
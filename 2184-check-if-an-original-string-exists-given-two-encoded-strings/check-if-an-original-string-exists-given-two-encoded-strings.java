
class Solution {

    boolean[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {

        dp = new boolean[s1.length() + 1][s2.length() + 1][2001];
        return solve(0, 0, s1, s2, 0);
    }

    public boolean solve(int i, int j, String s1, String s2, int diff) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        if (dp[i][j][diff+1000]) {
            return false;
        }

        boolean result = false;
        dp[i][j][diff+1000] = true;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int num = 0;

            for (int k = i; k < Math.min(s1.length(), i + 3)
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (solve(k + 1, j, s1, s2, diff + num)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && j < s2.length()&& Character.isDigit(s2.charAt(j))) {

            int num = 0;

            for (int k = j; k < Math.min(s2.length(), j + 3)
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (solve(i, k + 1, s1, s2, diff - num)) {
                    result = true;
                    break;
                }
            }
        }

        if (!result && diff > 0 && j < s2.length()&& Character.isLetter(s2.charAt(j))) {

            result = solve(i, j + 1, s1, s2, diff - 1);
        }

        if (!result && diff < 0 && i < s1.length()&& Character.isLetter(s1.charAt(i))) {

            result = solve(i + 1, j, s1, s2, diff + 1);
        }

        if (!result && diff == 0 && i < s1.length()
                && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && Character.isLetter(s1.charAt(i))) {

            result = solve(i + 1, j + 1, s1, s2, 0);
        }

        return result;
    }
}

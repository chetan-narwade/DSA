class Solution {
    int MOD = (int) 1e9 + 7;

    public int lengthAfterTransformations(String s, int t) {
        long freq[] = new long[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }
        long total = s.length();
        for (int i = 0; i < t; i++) {
            long dp = freq[25];
            long prev = 0;
            for (int j = 0; j < 26; j++) {
                long curr = freq[j];
                freq[j] = prev;
                prev = curr;
            }
            total = (total + dp) % MOD;
            freq[0] = (dp + freq[0]) % MOD;
            freq[1] = (dp + freq[1]) % MOD;
        }
        return (int) (total);
    }
}
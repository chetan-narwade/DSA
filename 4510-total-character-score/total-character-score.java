class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int result = 0;

        for(int i=0; i<limits.length; i++){
            result += Math.min(limits[i],solve(chars.charAt(i),word));
        }

        return result;
    }public int solve(char ch, String s){
        int cnt = 0;

        for(char newCh : s.toCharArray()){
            if(ch == newCh) cnt++;
        }

        return cnt;
    }
}
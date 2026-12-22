class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int cnt =0;

        for(char ch : s.toCharArray()){
            if(freq[ch-'a']==0) cnt++;

            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        int result = 0;

        for(int i=0; i<26; i++){
            if(freq[i]==0) continue;
            if(cnt<=k) break;

            result += freq[i]; 
            cnt--;  
        }

        return result;
    }
}
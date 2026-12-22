class Solution {
    public int minDeletion(String s, int k) {
        int cntarr[] = new int[26];
        int unique = 0;
        cntarr[0] = 0;
        for(int i = 0; i < s.length(); i++){
            if(cntarr[s.charAt(i) - 'a'] == 0) unique++;
            cntarr[s.charAt(i) - 'a']++;
        }
        if(unique <= k) return 0;
        int del = 0;
        while(unique > k){
            int min = Integer.MAX_VALUE;
            int idx = -1;
            for(int i = 0; i < 26; i++){
                if(cntarr[i] != 0 && cntarr[i] < min){
                    min = cntarr[i];
                    idx = i;
                }
            }
            unique -= 1;
            del += min;
            cntarr[idx] = 0;
        }
        return del;
    }
}
class Solution {
    public long appealSum(String s) {
        long cnt = 0;
        int n = s.length();
        int a[] = new int[26];
        
        for(int i = 0; i < n; i++){
            a[s.charAt(i) - 'a'] = i + 1;
            
            for(int j = 0; j < 26; j++){
                cnt += a[j];
            }         
            
        }
        return cnt;
    }
}
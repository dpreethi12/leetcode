class Solution {
    public long appealSum(String s) {
        long cnt = 0;
        int n = s.length();
        HashMap<Character, Integer> h = new HashMap<>();
        for(int i = 0; i < n; i++){
            h.put(s.charAt(i), i + 1);
            
            for(char c : h.keySet()){
                cnt += h.get(c);
            }
        }
        return cnt;
    }
}
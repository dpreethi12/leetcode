class Solution {
    String s1, s2;
    int n;
    int m;
    HashMap<String, Boolean> h = new HashMap<>(); 
    HashMap<String, Set<Integer>> p = new HashMap<>();
    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        m = s1.length();
        n = s2.length();
        return dp(0, 0, 0);
    }

    Set<Integer> partitions(String s){
        if(p.containsKey(s)) return p.get(s);
        HashSet<Integer> result = new HashSet<>();
        generatePartitions(s, 0, 0, result);
        p.put(s, result);
        return result;
    }

    void generatePartitions(String s, int idx, int sum, Set<Integer> result){

        if(idx == s.length()){
            result.add(sum);
            return;
        }

        for(int end = idx+1; end <= s.length(); end++){
            int value = Integer.parseInt(s.substring(idx, end));
            generatePartitions(s, end, sum+value, result);
        }
    }

    boolean dp(int i, int j, int bal){
        if(i == m && j == n) return bal == 0;

        String key = i + "," + j + "," + bal;
        if(h.containsKey(key)) return h.get(key);
        boolean ans = false;
        if(i < m && Character.isDigit(s1.charAt(i))){
            int ii = i;
            while(ii < m && Character.isDigit(s1.charAt(ii))){
                ii++;
            }
            for(int x : partitions(s1.substring(i, ii))){
                if(dp(ii, j, bal-x)){
                    ans = true;
                    break;
                } 
            }
        } else if(j < n && Character.isDigit(s2.charAt(j))){
            int jj = j;
            while(jj < n && Character.isDigit(s2.charAt(jj))){
                jj++;
            }
            for(int x : partitions(s2.substring(j, jj))){
                if(dp(i, jj, bal+x)){
                    ans = true;
                    break;
                } 
            }
        } else if(bal == 0){
            if(i < m && j < n && s1.charAt(i) == s2.charAt(j)){
                return dp(i+1, j+1, bal);
            }
        } else if(bal > 0){
            if(i < m){
                return dp(i+1, j, bal-1);
            }
        }else {
            if(j < n){
                return dp(i, j+1, bal+1);
            }
        }
        h.put(key, ans);
        return h.get(key);
    }
}
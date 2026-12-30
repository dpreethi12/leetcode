class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashSet<String> h = new HashSet<>();
        HashSet<String> dup = new HashSet<>();
        String[] unique = new String[arr.length];
        int p = 0;
        for(int i = 0; i < arr.length; i++){
            if(dup.contains(arr[i])){
                h.remove(arr[i]);
            }else{
                h.add(arr[i]);
                dup.add(arr[i]);
                unique[p++] = arr[i];
            }
        }
        p = 0;
        String ans = "";
        while(k > 0 && p < unique.length){
            if(h.contains(unique[p])){
                ans = unique[p];
                k--;
            }
            p++;
        }
        if(k != 0) return "";
        return ans;
    }
}
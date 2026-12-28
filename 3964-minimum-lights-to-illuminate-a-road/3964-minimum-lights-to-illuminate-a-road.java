class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int ans = 0;
        int p[] = new int[n];
        int s[] = new int[n];
        int x = 0;
        p[0] = lights[0];
        s[n-1] = lights[n-1];
        for(int i = 1; i < n; i++){
             x = Math.max(Math.max(x, lights[i - 1]),lights[i]);
            p[i] = x == 0? x : x--;
            //System.out.print(p[i]+" ");
        }
        //System.out.println();
        x = 0;
        for(int i = n - 2; i >= 0; i--){
            x = Math.max(Math.max(x, lights[i + 1]),lights[i]);
    
            s[i] = x == 0? x : x--;
             //System.out.print(s[i]+" ");
        }

        for(int i = 0; i < n; i++){
            if(p[i] != 0 || s[i] != 0) continue;
            if(i + 1 < n && p[i+1] == 0 && s[i+1] == 0){
                if(i + 2 < n) i += 2;
                else i++;
            }else{
                if(i + 1 < n) i++;
            }
            ans++;
        }
        return ans;
    }
}
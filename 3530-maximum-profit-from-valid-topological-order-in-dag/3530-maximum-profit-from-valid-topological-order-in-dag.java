class Solution {
    int memo[];
    int solve(int mask, int n, int[] indegree, ArrayList<ArrayList<Integer>> adj, int[] score){
        if(mask == (1 << n) - 1) return 0;
        if(memo[mask] != -1) return memo[mask];
        int maxProfit = 0;
        int pos = Integer.bitCount(mask) + 1;

        for(int i = 0; i < n; i++){
            if((mask & (1 << i)) != 0) continue;
            if(indegree[i] != 0) continue;

            for(int child : adj.get(i)){
                indegree[child]--;
            }
            maxProfit = Math.max(maxProfit, score[i]*pos+solve(mask|(1 << i), n, indegree, adj, score));
            
            for(int child : adj.get(i)){
                indegree[child]++;
            }
        }
        memo[mask] = maxProfit;
        return maxProfit;
    }
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] indegree = new int[n];
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<>());
        }
        for(int i = 0; i < edges.length; i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            indegree[edges[i][1]]++;
        }
        memo = new int[1 << n];
        Arrays.fill(memo, -1);
        return solve(0, n, indegree, adj, score);
       
    }
}
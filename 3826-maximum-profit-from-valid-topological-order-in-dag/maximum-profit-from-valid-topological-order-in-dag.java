class Solution {

    boolean[] visited;
    int[] value;
    int[] dp;

    public int maxProfit(int n, int[][] edges, int[] score) {

        Map<Integer, List<Integer>> graph = new HashMap<>();

        for(int i=0;i<n;i++){
            graph.put(i, new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){

            int u = edges[i][0];
            int v = edges[i][1];

            graph.get(u).add(v);
        }

        visited = new boolean[n];
        value = new int[n];

        int size = 1;

        // Generate powers of 2
        for(int i=0;i<n;i++){

            value[i] = size;
            size = size * 2;
        }

        dp = new int[size];

        return solve(graph, score, n, 0);
    }

    public int solve(Map<Integer, List<Integer>> graph,
                     int[] score, int position, int id) {

        // Base case
        if(position == 0){
            return 0;
        }

        // Memoization
        if(dp[id] != 0){
            return dp[id];
        }

        int max = 0;

        for(int i=0;i<score.length;i++){

            if(visited[i]){
                continue;
            }

            boolean possible = true;

            // Check whether all neighbours are visited
            for(int v:graph.get(i)){

                if(!visited[v]){
                    possible = false;
                    break;
                }
            }

            if(possible){

                visited[i] = true;

                int profit = score[i] * position
                           + solve(graph, score,
                                   position-1, id+value[i]);

                max = Math.max(max, profit);

                // Backtracking
                visited[i] = false;
            }
        }

        dp[id] = max;

        return max;
    }
}
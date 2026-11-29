class Solution {
    int[] parent;
    int[] rank;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];

        for(int i = 0; i < n; i++){
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for(int i = 0; i < requests.length; i++){
            int x = find(requests[i][0]);
            int y = find(requests[i][1]);

            boolean possible = true;

            for(int j = 0; j < restrictions.length; j++){
                int u = find(restrictions[j][0]);
                int v = find(restrictions[j][1]);

                if((x == u && y == v) || (x == v && y == u)){
                    possible = false;
                    break;
                }
            }

            if(possible){
                union(x, y);
                ans[i] = true;
            }
        }

        return ans;
    }

    public int find(int x) {
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);

        if(x_parent != y_parent){
            if(rank[x_parent] < rank[y_parent]){
                parent[x_parent] = y_parent;
            }
            else if(rank[x_parent] > rank[y_parent]){
                parent[y_parent] = x_parent;
            }
            else{
                parent[y_parent] = x_parent;
                rank[x_parent]++;
            }
        }
    }
}
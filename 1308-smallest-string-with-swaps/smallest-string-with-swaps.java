class Solution {
    int[] parent;
    int[] rank;
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        parent = new int[s.length()];
        rank = new int[s.length()];
        for (int i=0; i<parent.length; i++) {
            parent[i] = i;
            rank[i] = 0;
        }

        for(List<Integer>list:pairs){
            union(list.get(0), list.get(1));
        }
        HashMap<Integer, PriorityQueue<Character>> graph = new HashMap<>();
        for(int i=0;i<parent.length;i++){
            int root = find(i);
            if(!graph.containsKey(root)){
                graph.put(root, new PriorityQueue<>());
                graph.get(root).add(s.charAt(i));
            }else{
                graph.get(root).add(s.charAt(i));
            }
        }

        StringBuilder result = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char smallest = graph.get(parent[i]).poll();
            result.append(smallest);
        }
        return result.toString();
    }
    int find(int x) {
        if (parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x]);  // path compression
    }
    void union(int x, int y) {
        int x_parent = find(x);
        int y_parent = find(y);

        if (x_parent != y_parent) {
            if (rank[x_parent] < rank[y_parent]) {
                parent[x_parent] = y_parent;
            } else if (rank[x_parent] > rank[y_parent]) {
                parent[y_parent] = x_parent;
            } else {
                parent[y_parent] = x_parent;
                rank[x_parent]++;
            }
        }
    }
}
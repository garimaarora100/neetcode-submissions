class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n-1){
            return false;
        }
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<n; i++){
            adj.add(new ArrayList<>());
        }
        for(int[] edge : edges){
            int u= edge[0];
            int v = edge[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] visited = new boolean[n];
        if(hascycle(0, -1, adj, visited)){
            return false;
        }
        for(int i=0; i<n; i++){
            if(!visited[i]){
                return false;
            }
        }
        return true;
    }
    private boolean hascycle(int node, int parent, List<List<Integer>> adj, boolean[] visited){
        visited[node] = true;
        for(int neighbor : adj.get(node)){
            if(neighbor == parent){
                continue;
            }
            if(visited[neighbor]){
                return true;
            }
            if(hascycle(neighbor, node, adj, visited)){
                return true;
            }
        }
        return false;
    }
}

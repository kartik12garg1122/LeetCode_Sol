class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int[]vis=new int[n];
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        return f(source,destination,adj,vis);
    }
    public boolean f(int node,int target,ArrayList<ArrayList<Integer>>adj,int[]vis){
        if(node==target){
            return true;
        }
         vis[node]=1;
        for(int a:adj.get(node)){
            if(vis[a]==0){
            if(f(a,target,adj,vis))return true;
            }
        }
       
        return false;
    }
}
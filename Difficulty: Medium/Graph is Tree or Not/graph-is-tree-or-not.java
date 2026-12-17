class Solution {
    public boolean isTree(int V, int[][] edges) {
        // code here
        ArrayList<ArrayList<Integer>> g=new ArrayList<>();
        
        for(int i=0;i<V;i++)
            g.add(new ArrayList<>());
            
        for(int x[]:edges){
            g.get(x[0]).add(x[1]);
            g.get(x[1]).add(x[0]);
        }
        
        boolean vis[]=new boolean[V];
        int cnt=0;
        for(int i=0;i<V;i++){
            if(!vis[i]){
                if(isCycle(i,-1,vis,g))
                    return false;
                cnt++;
                if(cnt>1)
                    return false;
            }
        }
        
        return true;
    }
    private boolean isCycle(int s,int p,boolean vis[],ArrayList<ArrayList<Integer>> g){
        vis[s]=true;
        
        for(int x:g.get(s)){
            if(vis[x] && x!=p)
                return true;
            else if(!vis[x]){
                if(isCycle(x,s,vis,g))
                    return true;
            }
        }
        
        return false;
    }
}
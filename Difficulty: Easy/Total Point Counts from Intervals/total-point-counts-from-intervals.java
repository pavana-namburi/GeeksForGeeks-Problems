class Solution {
    public int[] pointCounts(int n, int[][] intervals) {
        // code here
        int a[]=new int[n];
        
        for(int x[]:intervals){
            a[x[0]]+=x[2];
            
            if(x[1]+1<n)
                a[x[1]+1]-=x[2];
        }
        
        int ans[]=new int[n];
        int sum=0;
        
        for(int i=0;i<n;i++){
            sum+=a[i];
            ans[i]=sum;
        }
        
        return ans;
    }
}
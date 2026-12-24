class Solution {
    public int longestEqualK(int[] arr, int k) {
        // code here
        int n=arr.length,j=0,ans=0;
        long sum=0;
        Deque<Integer> dq=new ArrayDeque<>();
        
        for(int i=0;i<n;i++){
            sum+=arr[i];
            
            while(!dq.isEmpty() && arr[dq.peekLast()]<=arr[i])
                dq.removeLast();
                
            dq.addLast(i);
            
            while(j<i && (long)(i-j+1)*arr[dq.peekFirst()]-sum>k){
                if(dq.peekFirst()==j)
                    dq.removeFirst();
                sum-=arr[j];
                j++;
            }
            
            ans=Math.max(ans,i-j+1);
        }
        
        return ans;
    }
}
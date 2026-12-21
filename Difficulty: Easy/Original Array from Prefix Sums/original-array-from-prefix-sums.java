class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> al=new ArrayList<Integer>();
        int n=presum.length;
        al.add(presum[0]);
        
        for(int i=1;i<n;i++){
            al.add(presum[i]-presum[i-1]);
        }
        
        return al;
    }
}
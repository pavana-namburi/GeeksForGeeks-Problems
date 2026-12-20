class Solution {
    public int longCommSubstr(String s1, String s2) {
        // code here
        int n=s1.length();
        int max=0,j=0;
        
        for(int i=0;i<n;i++){
            
           while(j<i && s2.indexOf(s1.substring(j,i+1))==-1)
                j++;
            
            if(s2.indexOf(s1.substring(j,i+1))!=-1){
                max=Math.max(max,i-j+1);
            }
        }
        
        return max;
    }
}
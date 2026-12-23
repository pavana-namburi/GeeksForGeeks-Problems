class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        // code here
        Deque<Integer> dq=new ArrayDeque<>();
        for(int x:arr){
            if(dq.isEmpty())
                dq.addFirst(x);
            else if(dq.peekFirst()<=x)
                dq.addFirst(x);
            else
                dq.addLast(x);
        }
        
        return new ArrayList<>(dq);
    }
}
class Solution {
    public int findIdxWinner(int n, int k){
        if(n==1) return 0;

        int idx = findIdxWinner(n-1, k);
        idx=(idx+k)%n;
        return idx;
    }
    public int findTheWinner(int n, int k) {
        /**
        // Simulation Queue method
        Queue<Integer> q = new LinkedList<>();
        for(int i=1;i<n+1;i++){
            q.add(i);
        }
        while(q.size()>1){
            for(int count=1;count<=k-1;count++){
                q.add(q.poll());
            }
            q.poll();
        }
        return q.poll();
        */

        // Recursion Method
        
        return findIdxWinner(n,k)+1;
    }
}
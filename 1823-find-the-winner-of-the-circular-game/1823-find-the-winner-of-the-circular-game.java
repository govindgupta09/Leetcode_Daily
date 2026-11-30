class Solution {
    public int findTheWinner(int n, int k) {
        Queue<Integer> q = new LinkedList<>();
        for(int i=1;i<n+1;i++){
            q.add(i);
        }
        // System.out.println(q.toString());
        while(q.size()>1){
            for(int count=1;count<=k-1;count++){
                q.add(q.poll());
            }
            q.poll();
        }
        return q.poll();
    }
}
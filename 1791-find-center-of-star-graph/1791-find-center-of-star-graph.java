class Solution {
    public int findCenter(int[][] edges) {
        int same = 0;
        if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
            same = edges[0][0];
        }
        if(edges[0][1] == edges[1][0] || edges[0][1] == edges[1][1]){
            same = edges[0][1];
        }
        return same;
    }
}
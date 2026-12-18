class Solution {
    public int minFlips(int a, int b, int c) {
        int flipCount = 0;
        while (a != 0 || b != 0 || c != 0) {
            int unitC = c&1;
            int unitA = a&1;
            int unitB = b&1;
            if (unitC == 1) {
                if(unitA == 0 && unitB == 0){
                    flipCount++;
                }
            }else{
            // if(unitC == 0){
                if(unitA == 1){
                    flipCount++;
                }
                if(unitB == 1){
                    flipCount++;
                }
            }
            a >>= 1;
            b >>= 1;
            c >>= 1;
        }
        return flipCount;
    }
}
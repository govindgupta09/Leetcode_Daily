class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        // return (left == 1 && right ==1)  ? 1 : (left & (left+1)); // Some TC not pass

        while(right>left){
            right =  right & (right-1);
        }
        return right;

        // int shiftCount = 0;
        // while(left != right){
        //     left = (left >> 1);
        //     right >>= 1;
        //     shiftCount++;
        // }
        // return (left<<shiftCount);
    }
}
class Solution {
    public int singleNumber(int[] nums) {
        int res = 0;
        for(int k=0;k<32;k++){
            int countZeroes = 0;
            int countOnes = 0;
            int temp = 1 << k;
            for(int num: nums){
                if((num & temp) == 0){
                    countZeroes++;
                }else{
                    countOnes++;
                }
            }
            if(countOnes%3== 1){
                res = res | temp;
            }
        }
        return res;
    }
}


// class Solution {
//     public int singleNumber(int[] nums) {
//         int res = 0;
//         for (int i = 0; i < 32; i++) {
//             int sum = 0;
//             for (int n : nums)
//                 if ((n >> i & 1) == 1)
//                     sum++;
//             sum %= 3;
//             res |= sum << i;
//         }
//         return res;
//     }
// }

// class Solution{
//     public int singleNumber(int[] nums) {
//     int ans = 0;
//     for(int i = 0; i < 32; i++) {
//         int sum = 0;
//         for(int j = 0; j < nums.length; j++) {
//             if(((nums[j] >> i) & 1) == 1) {
//                 sum++;
//                 sum %= 3;
//             }
//         }
//         if(sum != 0) {
//             ans |= sum << i;
//         }
//     }
//     return ans;
// }
// }
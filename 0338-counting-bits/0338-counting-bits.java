class Solution {
    public int[] countBits(int n) {
        int[] res = new int[n+1];
        if(n == 0) return res;
        res[0] = 0;
        for(int i=1; i<n+1;i++){
            if(i%2 != 0){
                res[i] = res[i/2]+1;
            }else{
                res[i] = res[i/2];
            }
        }
        return res;
    }
}


// class Solution {
//     public int[] countBits(int n) {
//         // Integer i1 = Integer.valueOf("25",8);  // Wrapper class ..!
//         int []ans = new int[n+1];
//         // int count = 0;
//         // int num = 0;
//         // while(num<=n){
//         //     for(int i=0;i<32;i++){
//         //         int isOne = num&1;
//         //         if(isOne == 1){
//         //             count++;
//         //         }
//         //         num = num>>1;
//         //     }
//         //     ans[num]=count;
//         //     num++;
//         // }
//         // for(int ele:ans){
//         //     System.out.print(ele+" ");
//         // }
//         // return ans;
//         int anss[] = new int[n + 1];
//         int x=0;
//         while (x<=n) {
//             int num = x;
//             int count = 0;
//             for (int i = 0; i < 32; i++) {
//                 int isOne = num & 1;
//                 if (isOne == 1) {
//                     count++;
//                 }
//                 num = num >> 1;
//             }
//             anss[x++] = count;
//         }
//         return anss;
//     }
// }
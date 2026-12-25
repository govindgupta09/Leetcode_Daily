class Solution {
    public int maximumXorProduct(long a, long b, int n) {
        long modulo = 1_000_000_007L;
        long aXorx = 0;
        long bXorx = 0;

        // Bits that cannot be changed by x
        for (int i = 49; i >= n; i--) {
            long a_ith_bit = (a >> i) & 1;
            long b_ith_bit = (b >> i) & 1;

            if (a_ith_bit == 1) {
                aXorx |= (1L << i);
            }

            if (b_ith_bit == 1) {
                bXorx |= (1L << i);
            }
        }

        // Bits that can be changed by x
        for (int i = n - 1; i >= 0; i--) {
            long a_ith_bit = (a >> i) & 1;
            long b_ith_bit = (b >> i) & 1;

            if (a_ith_bit == b_ith_bit) {
                // Make both bits 1
                aXorx |= (1L << i);
                bXorx |= (1L << i);
            } else {
                // Give the set bit to the smaller number
                if (aXorx <= bXorx) {
                    aXorx |= (1L << i);
                } else {
                    bXorx |= (1L << i);
                }
            }
        }

        return (int)(((aXorx % modulo) *
                      (bXorx % modulo)) % modulo);
    }
}
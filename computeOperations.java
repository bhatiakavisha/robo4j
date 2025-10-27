class Solution {
    public int[] computeOperations(int x, int y) {
        int[] res = new int[5];
        res[0] = x + y; // Sum
        res[1] = x - y; // Difference
        res[2] = x * y; // Product
        res[3] = x / y; // Quotient
        res[4] = x % y; // Remainder
        return res;
    }
}

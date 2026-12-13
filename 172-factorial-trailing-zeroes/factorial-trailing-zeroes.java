class Solution {
    public int trailingZeroes(int n) {
        // O(1), O(1)
        return n/5 + n/(5*5) + n/(5*5*5) + n/(5*5*5*5) + n/(5*5*5*5*5);
    }
}
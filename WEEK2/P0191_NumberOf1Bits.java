/**
 * 191. Number of 1 Bits (Easy)
 * https://leetcode.com/problems/number-of-1-bits/
 *
 * Approach: Brian Kernighan's trick, n & (n - 1) clears the lowest set bit.
 * Time: O(k) where k = number of set bits, Space: O(1)
 */
public class P0191_NumberOf1Bits {

    static class Solution {
        public int hammingWeight(int n) {
            int count = 0;
            while (n != 0) {
                n &= (n - 1);
                count++;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Number of 1 Bits");
        System.out.println(s.hammingWeight(11) + "  expected 3");
        System.out.println(s.hammingWeight(128) + "  expected 1");
        System.out.println(s.hammingWeight(2147483645) + "  expected 30");
    }
}

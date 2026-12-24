/**
 * 342. Power of Four (Easy)
 * https://leetcode.com/problems/power-of-four/
 *
 * Approach: exactly one set bit (power of two) AND that bit is at an even position
 * (mask 0x55555555 = 0101...0101).
 * Time: O(1), Space: O(1)
 */
public class Problem0342PowerOfFour {

    static class Solution {
        public boolean isPowerOfFour(int n) {
            return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Power of Four");
        System.out.println(s.isPowerOfFour(16) + "  expected true");
        System.out.println(s.isPowerOfFour(5) + "  expected false");
        System.out.println(s.isPowerOfFour(1) + "  expected true");
        System.out.println(s.isPowerOfFour(8) + "  expected false");
    }
}

/**
 * 231. Power of Two (Easy)
 * https://leetcode.com/problems/power-of-two/
 *
 * Approach: a power of two has exactly one set bit, so n & (n - 1) == 0.
 * Time: O(1), Space: O(1)
 */
public class P0231_PowerOfTwo {

    static class Solution {
        public boolean isPowerOfTwo(int n) {
            return n > 0 && (n & (n - 1)) == 0;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Power of Two");
        System.out.println(s.isPowerOfTwo(1) + "  expected true");
        System.out.println(s.isPowerOfTwo(16) + "  expected true");
        System.out.println(s.isPowerOfTwo(3) + "  expected false");
    }
}

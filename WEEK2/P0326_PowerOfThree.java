/**
 * 326. Power of Three (Easy)
 * https://leetcode.com/problems/power-of-three/
 *
 * Approach: 3^19 = 1162261467 is the largest power of three in an int.
 * 3 is prime, so every divisor of 3^19 is a power of three.
 * Time: O(1), Space: O(1)
 */
public class P0326_PowerOfThree {

    static class Solution {
        public boolean isPowerOfThree(int n) {
            return n > 0 && 1162261467 % n == 0;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Power of Three");
        System.out.println(s.isPowerOfThree(27) + "  expected true");
        System.out.println(s.isPowerOfThree(0) + "  expected false");
        System.out.println(s.isPowerOfThree(-1) + "  expected false");
        System.out.println(s.isPowerOfThree(45) + "  expected false");
    }
}

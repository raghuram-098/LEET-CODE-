/**
 * 372. Super Pow (Medium)
 * https://leetcode.com/problems/super-pow/
 *
 * Approach: process digits left to right using a^(10x + d) = (a^x)^10 * a^d (mod 1337).
 * Time: O(n) for n digits, Space: O(1)
 */
public class P0372_SuperPow {

    static class Solution {
        private static final int MOD = 1337;

        private int powMod(int base, int exp) {
            base %= MOD;
            int result = 1;
            while (exp > 0) {
                if ((exp & 1) == 1) {
                    result = (result * base) % MOD;
                }
                base = (base * base) % MOD;
                exp >>= 1;
            }
            return result;
        }

        public int superPow(int a, int[] b) {
            int result = 1;
            for (int digit : b) {
                result = (powMod(result, 10) * powMod(a, digit)) % MOD;
            }
            return result;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Super Pow");
        System.out.println(s.superPow(2, new int[]{3}) + "  expected 8");
        System.out.println(s.superPow(2, new int[]{1, 0}) + "  expected 1024");
        System.out.println(s.superPow(1, new int[]{4, 3, 3, 8, 5, 2}) + "  expected 1");
    }
}

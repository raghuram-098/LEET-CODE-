/**
 * 1922. Count Good Numbers (Medium)
 * https://leetcode.com/problems/count-good-numbers/
 *
 * Approach: even indices have 5 choices, odd indices have 4 choices:
 * answer = 5^ceil(n/2) * 4^floor(n/2) mod 1e9+7, using fast exponentiation.
 * Time: O(log n), Space: O(1)
 */
public class Problem1922CountGoodNumbers {

    static class Solution {
        private static final long MOD = 1_000_000_007L;

        private long power(long base, long exp) {
            long result = 1;
            base %= MOD;
            while (exp > 0) {
                if ((exp & 1) == 1) {
                    result = (result * base) % MOD;
                }
                base = (base * base) % MOD;
                exp >>= 1;
            }
            return result;
        }

        public int countGoodNumbers(long n) {
            long evenPositions = (n + 1) / 2;
            long oddPositions = n / 2;
            return (int) ((power(5, evenPositions) * power(4, oddPositions)) % MOD);
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Count Good Numbers");
        System.out.println(s.countGoodNumbers(1) + "  expected 5");
        System.out.println(s.countGoodNumbers(4) + "  expected 400");
        System.out.println(s.countGoodNumbers(50) + "  expected 564908303");
    }
}

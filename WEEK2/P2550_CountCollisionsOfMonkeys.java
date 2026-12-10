/**
 * 2550. Count Collisions of Monkeys on a Polygon (Medium)
 * https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/
 *
 * Approach: 2^n total moves, only 2 are collision-free (all same direction),
 * so the answer is 2^n - 2 (mod 1e9+7), using fast exponentiation.
 * Time: O(log n), Space: O(1)
 */
public class P2550_CountCollisionsOfMonkeys {

    static class Solution {
        private static final long MOD = 1_000_000_007L;

        public int monkeyMove(int n) {
            long total = 1;
            long base = 2;
            long exp = n;
            while (exp > 0) {
                if ((exp & 1) == 1) {
                    total = (total * base) % MOD;
                }
                base = (base * base) % MOD;
                exp >>= 1;
            }
            return (int) ((total - 2 + MOD) % MOD);
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Count Collisions of Monkeys on a Polygon");
        System.out.println(s.monkeyMove(3) + "  expected 6");
        System.out.println(s.monkeyMove(4) + "  expected 14");
    }
}

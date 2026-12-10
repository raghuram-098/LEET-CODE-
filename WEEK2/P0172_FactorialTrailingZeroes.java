/**
 * 172. Factorial Trailing Zeroes (Medium)
 * https://leetcode.com/problems/factorial-trailing-zeroes/
 *
 * Approach: count factors of 5 in n!  =  n/5 + n/25 + n/125 + ...
 * Time: O(log5 n), Space: O(1)
 */
public class P0172_FactorialTrailingZeroes {

    static class Solution {
        public int trailingZeroes(int n) {
            int count = 0;
            while (n > 0) {
                n /= 5;
                count += n;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Factorial Trailing Zeroes");
        System.out.println(s.trailingZeroes(3) + "  expected 0");
        System.out.println(s.trailingZeroes(5) + "  expected 1");
        System.out.println(s.trailingZeroes(0) + "  expected 0");
        System.out.println(s.trailingZeroes(100) + "  expected 24");
    }
}

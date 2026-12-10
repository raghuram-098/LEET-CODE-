/**
 * 29. Divide Two Integers (Medium)
 * https://leetcode.com/problems/divide-two-integers/
 *
 * Approach: binary long division with shifts (no *, /, %).
 * Only overflow case: MIN_VALUE / -1.
 * Time: O(1) (32 iterations), Space: O(1)
 */
public class P0029_DivideTwoIntegers {

    static class Solution {
        public int divide(int dividend, int divisor) {
            if (dividend == Integer.MIN_VALUE && divisor == -1) {
                return Integer.MAX_VALUE;
            }

            boolean negative = (dividend < 0) ^ (divisor < 0);
            long a = Math.abs((long) dividend);
            long b = Math.abs((long) divisor);

            long quotient = 0;
            for (int shift = 31; shift >= 0; shift--) {
                if ((a >> shift) >= b) {
                    a -= b << shift;
                    quotient += 1L << shift;
                }
            }
            return negative ? (int) -quotient : (int) quotient;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Divide Two Integers");
        System.out.println(s.divide(10, 3) + "  expected 3");
        System.out.println(s.divide(7, -3) + "  expected -2");
        System.out.println(s.divide(Integer.MIN_VALUE, -1) + "  expected 2147483647");
        System.out.println(s.divide(Integer.MIN_VALUE, 1) + "  expected -2147483648");
    }
}

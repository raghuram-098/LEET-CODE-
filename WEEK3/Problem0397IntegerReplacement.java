/**
 * 397. Integer Replacement (Medium)
 * https://leetcode.com/problems/integer-replacement/
 *
 * Approach: greedy on the last two bits. Even: halve. Odd ending in 01: subtract 1.
 * Odd ending in 11: add 1 (special case 3: subtract 1). Uses long to avoid overflow on n + 1.
 * Time: O(log n), Space: O(1)
 */
public class Problem0397IntegerReplacement {

    static class Solution {
        public int integerReplacement(int n) {
            long x = n;
            int steps = 0;
            while (x != 1) {
                if ((x & 1) == 0) {
                    x >>= 1;
                } else if (x == 3 || (x & 3) == 1) {
                    x--;
                } else {
                    x++;
                }
                steps++;
            }
            return steps;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Integer Replacement");
        System.out.println(s.integerReplacement(8) + "  expected 3");
        System.out.println(s.integerReplacement(7) + "  expected 4");
        System.out.println(s.integerReplacement(4) + "  expected 2");
        System.out.println(s.integerReplacement(Integer.MAX_VALUE) + "  expected 32");
    }
}

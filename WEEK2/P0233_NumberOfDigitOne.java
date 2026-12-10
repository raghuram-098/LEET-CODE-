/**
 * 233. Number of Digit One (Hard)
 * https://leetcode.com/problems/number-of-digit-one/
 *
 * Approach: count 1s position by position using high / cur / low digit split.
 * Time: O(log n), Space: O(1)
 */
public class P0233_NumberOfDigitOne {

    static class Solution {
        public int countDigitOne(int n) {
            long count = 0;
            for (long place = 1; place <= n; place *= 10) {
                long high = n / (place * 10);
                long cur = (n / place) % 10;
                long low = n % place;

                count += high * place;
                if (cur > 1) {
                    count += place;
                } else if (cur == 1) {
                    count += low + 1;
                }
            }
            return (int) count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Number of Digit One");
        System.out.println(s.countDigitOne(13) + "  expected 6");
        System.out.println(s.countDigitOne(0) + "  expected 0");
        System.out.println(s.countDigitOne(1000000000) + "  expected 900000001");
    }
}

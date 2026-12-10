/**
 * 1137. N-th Tribonacci Number (Easy)
 * https://leetcode.com/problems/n-th-tribonacci-number/
 *
 * Approach: iterative, keep the last three values.
 * Time: O(n), Space: O(1)
 */
public class P1137_NthTribonacciNumber {

    static class Solution {
        public int tribonacci(int n) {
            if (n == 0) return 0;
            if (n <= 2) return 1;
            int a = 0, b = 1, c = 1;
            for (int i = 3; i <= n; i++) {
                int next = a + b + c;
                a = b;
                b = c;
                c = next;
            }
            return c;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("N-th Tribonacci Number");
        System.out.println(s.tribonacci(4) + "  expected 4");
        System.out.println(s.tribonacci(25) + "  expected 1389537");
    }
}

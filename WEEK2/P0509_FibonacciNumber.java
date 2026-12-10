/**
 * 509. Fibonacci Number (Easy)
 * https://leetcode.com/problems/fibonacci-number/
 *
 * Approach: iterative, keep only the last two values.
 * (Naive recursion is T(n) = T(n-1) + T(n-2) + O(1) -> O(2^n); this avoids it.)
 * Time: O(n), Space: O(1)
 */
public class P0509_FibonacciNumber {

    static class Solution {
        public int fib(int n) {
            if (n < 2) return n;
            int prev = 0, curr = 1;
            for (int i = 2; i <= n; i++) {
                int next = prev + curr;
                prev = curr;
                curr = next;
            }
            return curr;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Fibonacci Number");
        System.out.println(s.fib(2) + "  expected 1");
        System.out.println(s.fib(3) + "  expected 2");
        System.out.println(s.fib(4) + "  expected 3");
    }
}

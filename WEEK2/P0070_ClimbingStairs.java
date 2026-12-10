/**
 * 70. Climbing Stairs (Easy)
 * https://leetcode.com/problems/climbing-stairs/
 *
 * Approach: ways(i) = ways(i-1) + ways(i-2), rolled with two variables.
 * Time: O(n), Space: O(1)
 */
public class P0070_ClimbingStairs {

    static class Solution {
        public int climbStairs(int n) {
            if (n <= 2) return n;
            int prev = 1, curr = 2;
            for (int i = 3; i <= n; i++) {
                int next = prev + curr;
                prev = curr;
                curr = next;
            }
            return curr;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Climbing Stairs");
        System.out.println(s.climbStairs(2) + "  expected 2");
        System.out.println(s.climbStairs(3) + "  expected 3");
        System.out.println(s.climbStairs(45) + "  expected 1836311903");
    }
}

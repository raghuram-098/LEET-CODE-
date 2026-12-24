/**
 * 1823. Find the Winner of the Circular Game (Medium)
 * https://leetcode.com/problems/find-the-winner-of-the-circular-game/
 *
 * Approach: Josephus recurrence  f(1) = 0,  f(size) = (f(size - 1) + k) % size  (0-based).
 * Written iteratively, answer is f(n) + 1.
 * Time: O(n), Space: O(1)
 */
public class Problem1823FindTheWinnerOfTheCircularGame {

    static class Solution {
        public int findTheWinner(int n, int k) {
            int winner = 0;
            for (int size = 2; size <= n; size++) {
                winner = (winner + k) % size;
            }
            return winner + 1;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Find the Winner of the Circular Game");
        System.out.println(s.findTheWinner(5, 2) + "  expected 3");
        System.out.println(s.findTheWinner(6, 5) + "  expected 1");
    }
}

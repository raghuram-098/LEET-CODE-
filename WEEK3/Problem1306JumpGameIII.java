import java.util.ArrayDeque;
import java.util.Queue;

/**
 * 1306. Jump Game III (Medium)
 * https://leetcode.com/problems/jump-game-iii/
 *
 * Approach: BFS over indices with a visited array
 * (iterative, so no deep recursion / stack overflow for 5 * 10^4 elements).
 * Time: O(n), Space: O(n)
 */
public class Problem1306JumpGameIII {

    static class Solution {
        public boolean canReach(int[] arr, int start) {
            int n = arr.length;
            boolean[] visited = new boolean[n];
            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            visited[start] = true;

            while (!queue.isEmpty()) {
                int i = queue.poll();
                if (arr[i] == 0) return true;

                int forward = i + arr[i];
                int backward = i - arr[i];

                if (forward < n && !visited[forward]) {
                    visited[forward] = true;
                    queue.add(forward);
                }
                if (backward >= 0 && !visited[backward]) {
                    visited[backward] = true;
                    queue.add(backward);
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Jump Game III");
        System.out.println(s.canReach(new int[]{4, 2, 3, 0, 3, 1, 2}, 5) + "  expected true");
        System.out.println(s.canReach(new int[]{4, 2, 3, 0, 3, 1, 2}, 0) + "  expected true");
        System.out.println(s.canReach(new int[]{3, 0, 2, 1, 2}, 2) + "  expected false");
    }
}

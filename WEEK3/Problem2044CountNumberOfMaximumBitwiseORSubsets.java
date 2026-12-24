/**
 * 2044. Count Number of Maximum Bitwise-OR Subsets (Medium)
 * https://leetcode.com/problems/count-number-of-maximum-bitwise-or-subsets/
 *
 * Approach: the maximum OR is the OR of the whole array. Backtracking: for each element,
 * skip it or take it, and count the choices whose OR equals the maximum.
 * Recurrence: T(n) = 2 T(n - 1) + O(1)
 * Time: O(2^n), Space: O(n) call stack
 */
public class Problem2044CountNumberOfMaximumBitwiseORSubsets {

    static class Solution {
        private int target;

        public int countMaxOrSubsets(int[] nums) {
            target = 0;
            for (int x : nums) {
                target |= x;
            }
            return dfs(nums, 0, 0);
        }

        private int dfs(int[] nums, int index, int currentOr) {
            if (index == nums.length) {
                return currentOr == target ? 1 : 0;
            }
            int skip = dfs(nums, index + 1, currentOr);
            int take = dfs(nums, index + 1, currentOr | nums[index]);
            return skip + take;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Count Number of Maximum Bitwise-OR Subsets");
        System.out.println(s.countMaxOrSubsets(new int[]{3, 1}) + "  expected 2");
        System.out.println(s.countMaxOrSubsets(new int[]{2, 2, 2}) + "  expected 7");
        System.out.println(s.countMaxOrSubsets(new int[]{3, 2, 1, 5}) + "  expected 6");
    }
}

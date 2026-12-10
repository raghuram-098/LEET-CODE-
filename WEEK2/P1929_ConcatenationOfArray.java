import java.util.Arrays;

/**
 * 1929. Concatenation of Array (Easy)
 * https://leetcode.com/problems/concatenation-of-array/
 *
 * Approach: write nums[i] at index i and i + n in one pass.
 * Time: O(n), Space: O(n)
 */
public class P1929_ConcatenationOfArray {

    static class Solution {
        public int[] getConcatenation(int[] nums) {
            int n = nums.length;
            int[] ans = new int[2 * n];
            for (int i = 0; i < n; i++) {
                ans[i] = nums[i];
                ans[i + n] = nums[i];
            }
            return ans;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Concatenation of Array");
        System.out.println(Arrays.toString(s.getConcatenation(new int[]{1, 2, 1})) + "  expected [1, 2, 1, 1, 2, 1]");
        System.out.println(Arrays.toString(s.getConcatenation(new int[]{1, 3, 2, 1})) + "  expected [1, 3, 2, 1, 1, 3, 2, 1]");
    }
}

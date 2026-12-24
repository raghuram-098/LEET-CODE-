/**
 * 486. Predict the Winner (Medium)
 * https://leetcode.com/problems/predict-the-winner/
 *
 * Approach: interval DP on score difference (current player minus opponent):
 *   dp[i][j] = max(nums[i] - dp[i+1][j], nums[j] - dp[i][j-1])
 * Compressed to a single row. Player 1 wins or ties when dp[0][n-1] >= 0.
 * Time: O(n^2), Space: O(n)
 */
public class Problem0486PredictTheWinner {

    static class Solution {
        public boolean predictTheWinner(int[] nums) {
            int n = nums.length;
            int[] dp = new int[n];
            for (int i = n - 1; i >= 0; i--) {
                dp[i] = nums[i];
                for (int j = i + 1; j < n; j++) {
                    dp[j] = Math.max(nums[i] - dp[j], nums[j] - dp[j - 1]);
                }
            }
            return dp[n - 1] >= 0;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Predict the Winner");
        System.out.println(s.predictTheWinner(new int[]{1, 5, 2}) + "  expected false");
        System.out.println(s.predictTheWinner(new int[]{1, 5, 233, 7}) + "  expected true");
    }
}

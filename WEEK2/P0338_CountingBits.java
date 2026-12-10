import java.util.Arrays;

/**
 * 338. Counting Bits (Easy)
 * https://leetcode.com/problems/counting-bits/
 *
 * Approach: bits(i) = bits(i >> 1) + (i & 1), built bottom-up (DP).
 * Time: O(n), Space: O(n)
 */
public class P0338_CountingBits {

    static class Solution {
        public int[] countBits(int n) {
            int[] ans = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                ans[i] = ans[i >> 1] + (i & 1);
            }
            return ans;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Counting Bits");
        System.out.println(Arrays.toString(s.countBits(2)) + "  expected [0, 1, 1]");
        System.out.println(Arrays.toString(s.countBits(5)) + "  expected [0, 1, 1, 2, 1, 2]");
    }
}

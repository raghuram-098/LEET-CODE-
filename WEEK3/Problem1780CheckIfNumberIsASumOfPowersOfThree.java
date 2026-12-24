/**
 * 1780. Check if Number is a Sum of Powers of Three (Medium)
 * https://leetcode.com/problems/check-if-number-is-a-sum-of-powers-of-three/
 *
 * Approach: distinct powers of three means the base-3 form uses only digits 0 and 1.
 * Time: O(log3 n), Space: O(1)
 */
public class Problem1780CheckIfNumberIsASumOfPowersOfThree {

    static class Solution {
        public boolean checkPowersOfThree(int n) {
            while (n > 0) {
                if (n % 3 == 2) {
                    return false;
                }
                n /= 3;
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Check if Number is a Sum of Powers of Three");
        System.out.println(s.checkPowersOfThree(12) + "  expected true");
        System.out.println(s.checkPowersOfThree(91) + "  expected true");
        System.out.println(s.checkPowersOfThree(21) + "  expected false");
    }
}

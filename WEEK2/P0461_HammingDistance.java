/**
 * 461. Hamming Distance (Easy)
 * https://leetcode.com/problems/hamming-distance/
 *
 * Approach: XOR marks differing bits; count them with Brian Kernighan's trick.
 * Time: O(k) where k = number of differing bits, Space: O(1)
 */
public class P0461_HammingDistance {

    static class Solution {
        public int hammingDistance(int x, int y) {
            int diff = x ^ y;
            int count = 0;
            while (diff != 0) {
                diff &= (diff - 1);
                count++;
            }
            return count;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Hamming Distance");
        System.out.println(s.hammingDistance(1, 4) + "  expected 2");
        System.out.println(s.hammingDistance(3, 1) + "  expected 1");
    }
}

/**
 * 125. Valid Palindrome (Easy)
 * https://leetcode.com/problems/valid-palindrome/
 *
 * Approach: two pointers from both ends. Skip non-alphanumeric characters,
 * compare the rest case-insensitively.
 * Time: O(n), Space: O(1)
 */
public class Problem0125ValidPalindrome {

    static class Solution {
        public boolean isPalindrome(String s) {
            if (s.isEmpty()) {
                return true;
            }
            int start = 0;
            int last = s.length() - 1;
            while (start <= last) {
                char currFirst = s.charAt(start);
                char currLast = s.charAt(last);
                if (!Character.isLetterOrDigit(currFirst)) {
                    start++;
                } else if (!Character.isLetterOrDigit(currLast)) {
                    last--;
                } else {
                    if (Character.toLowerCase(currFirst) != Character.toLowerCase(currLast)) {
                        return false;
                    }
                    start++;
                    last--;
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Valid Palindrome");
        System.out.println(s.isPalindrome("A man, a plan, a canal: Panama") + "  expected true");
        System.out.println(s.isPalindrome("race a car") + "  expected false");
        System.out.println(s.isPalindrome(" ") + "  expected true");
        System.out.println(s.isPalindrome("0P") + "  expected false");
    }
}

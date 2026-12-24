import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 394. Decode String (Medium)
 * https://leetcode.com/problems/decode-string/
 *
 * Approach: two stacks (repeat counts and the text built before each '[').
 * This is the explicit-stack version of the recursive solution.
 * Time: O(L) where L = decoded length, Space: O(L)
 */
public class Problem0394DecodeString {

    static class Solution {
        public String decodeString(String s) {
            Deque<Integer> counts = new ArrayDeque<>();
            Deque<StringBuilder> prefixes = new ArrayDeque<>();
            StringBuilder current = new StringBuilder();
            int num = 0;

            for (char c : s.toCharArray()) {
                if (Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                } else if (c == '[') {
                    counts.push(num);
                    prefixes.push(current);
                    current = new StringBuilder();
                    num = 0;
                } else if (c == ']') {
                    int times = counts.pop();
                    StringBuilder decoded = prefixes.pop();
                    for (int i = 0; i < times; i++) {
                        decoded.append(current);
                    }
                    current = decoded;
                } else {
                    current.append(c);
                }
            }
            return current.toString();
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Decode String");
        System.out.println(s.decodeString("3[a]2[bc]") + "  expected aaabcbc");
        System.out.println(s.decodeString("3[a2[c]]") + "  expected accaccacc");
        System.out.println(s.decodeString("2[abc]3[cd]ef") + "  expected abcabccdcdcdef");
    }
}

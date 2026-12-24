import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 241. Different Ways to Add Parentheses (Medium)
 * https://leetcode.com/problems/different-ways-to-add-parentheses/
 *
 * Approach: divide and conquer. Every operator can be the last one evaluated:
 * solve left and right substrings recursively and combine all pairs. Memoized per substring.
 * Time/Space: proportional to the Catalan number of operators (output size).
 */
public class Problem0241DifferentWaysToAddParentheses {

    static class Solution {
        private Map<String, List<Integer>> memo = new HashMap<>();

        public List<Integer> diffWaysToCompute(String expression) {
            if (memo.containsKey(expression)) {
                return memo.get(expression);
            }
            List<Integer> results = new ArrayList<>();
            for (int i = 0; i < expression.length(); i++) {
                char c = expression.charAt(i);
                if (c == '+' || c == '-' || c == '*') {
                    List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                    List<Integer> right = diffWaysToCompute(expression.substring(i + 1));
                    for (int a : left) {
                        for (int b : right) {
                            if (c == '+') results.add(a + b);
                            else if (c == '-') results.add(a - b);
                            else results.add(a * b);
                        }
                    }
                }
            }
            if (results.isEmpty()) {
                results.add(Integer.parseInt(expression));
            }
            memo.put(expression, results);
            return results;
        }
    }

    private static List<Integer> sorted(List<Integer> list) {
        List<Integer> copy = new ArrayList<>(list);
        Collections.sort(copy);
        return copy;
    }

    public static void main(String[] args) {
        System.out.println("Different Ways to Add Parentheses");
        System.out.println(sorted(new Solution().diffWaysToCompute("2-1-1")) + "  expected [0, 2]");
        System.out.println(sorted(new Solution().diffWaysToCompute("2*3-4*5")) + "  expected [-34, -14, -10, -10, 10]");
    }
}

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 1106. Parsing A Boolean Expression (Hard)
 * https://leetcode.com/problems/parsing-a-boolean-expression/
 *
 * Approach: stack. On ')' pop operands back to '(', pop the operator, evaluate,
 * and push the result. Only track whether a 't' and an 'f' were seen.
 * Time: O(n), Space: O(n)
 */
public class Problem1106ParsingABooleanExpression {

    static class Solution {
        public boolean parseBoolExpr(String expression) {
            Deque<Character> stack = new ArrayDeque<>();

            for (char c : expression.toCharArray()) {
                if (c == ',') continue;

                if (c != ')') {
                    stack.push(c);
                    continue;
                }

                boolean hasTrue = false, hasFalse = false;
                while (stack.peek() != '(') {
                    if (stack.pop() == 't') hasTrue = true;
                    else hasFalse = true;
                }
                stack.pop();
                char op = stack.pop();

                boolean result;
                if (op == '!') {
                    result = hasFalse;
                } else if (op == '&') {
                    result = !hasFalse;
                } else {
                    result = hasTrue;
                }
                stack.push(result ? 't' : 'f');
            }
            return stack.pop() == 't';
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Parsing A Boolean Expression");
        System.out.println(s.parseBoolExpr("&(|(f))") + "  expected false");
        System.out.println(s.parseBoolExpr("|(f,f,f,t)") + "  expected true");
        System.out.println(s.parseBoolExpr("!(&(f,t))") + "  expected true");
    }
}

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;
import java.util.TreeMap;

/**
 * 726. Number of Atoms (Hard)
 * https://leetcode.com/problems/number-of-atoms/
 *
 * Approach: stack of TreeMaps, one per open parenthesis level (TreeMap keeps names sorted).
 * On ')' multiply the group's counts and merge them into the level below.
 * Time: O(n * k) worst case (k = distinct elements), Space: O(n)
 */
public class Problem0726NumberOfAtoms {

    static class Solution {
        public String countOfAtoms(String formula) {
            Deque<Map<String, Integer>> stack = new ArrayDeque<>();
            stack.push(new TreeMap<>());
            int n = formula.length();
            int i = 0;

            while (i < n) {
                char c = formula.charAt(i);
                if (c == '(') {
                    stack.push(new TreeMap<>());
                    i++;
                } else if (c == ')') {
                    i++;
                    int start = i;
                    while (i < n && Character.isDigit(formula.charAt(i))) i++;
                    int mult = (i > start) ? Integer.parseInt(formula.substring(start, i)) : 1;

                    Map<String, Integer> top = stack.pop();
                    Map<String, Integer> below = stack.peek();
                    for (Map.Entry<String, Integer> e : top.entrySet()) {
                        below.merge(e.getKey(), e.getValue() * mult, Integer::sum);
                    }
                } else {
                    int start = i++;
                    while (i < n && Character.isLowerCase(formula.charAt(i))) i++;
                    String name = formula.substring(start, i);

                    start = i;
                    while (i < n && Character.isDigit(formula.charAt(i))) i++;
                    int count = (i > start) ? Integer.parseInt(formula.substring(start, i)) : 1;

                    stack.peek().merge(name, count, Integer::sum);
                }
            }

            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, Integer> e : stack.peek().entrySet()) {
                sb.append(e.getKey());
                if (e.getValue() > 1) sb.append(e.getValue());
            }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("Number of Atoms");
        System.out.println(s.countOfAtoms("H2O") + "  expected H2O");
        System.out.println(s.countOfAtoms("Mg(OH)2") + "  expected H2MgO2");
        System.out.println(s.countOfAtoms("K4(ON(SO3)2)2") + "  expected K4N2O14S4");
    }
}

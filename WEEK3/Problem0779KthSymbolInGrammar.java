/**
 * 779. K-th Symbol in Grammar (Medium)
 * https://leetcode.com/problems/k-th-symbol-in-grammar/
 *
 * Approach: recursion on the parent. Position k in row n has parent (k + 1) / 2 in row n - 1.
 * Odd k is the left child (same value as parent), even k is the right child (flipped).
 * Recurrence: T(n) = T(n - 1) + O(1)
 * Time: O(n), Space: O(n) call stack (at most 30 levels)
 */
public class Problem0779KthSymbolInGrammar {

    static class Solution {
        public int kthGrammar(int n, int k) {
            if (n == 1) return 0;
            int parent = kthGrammar(n - 1, (k + 1) / 2);
            return (k % 2 == 1) ? parent : 1 - parent;
        }
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        System.out.println("K-th Symbol in Grammar");
        System.out.println(s.kthGrammar(1, 1) + "  expected 0");
        System.out.println(s.kthGrammar(2, 1) + "  expected 0");
        System.out.println(s.kthGrammar(2, 2) + "  expected 1");
        System.out.println(s.kthGrammar(3, 3) + "  expected 1");
    }
}

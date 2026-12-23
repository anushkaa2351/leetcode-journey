import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        build("", 0, 0, n, result);
        return result;
    }

    private void build(String current, int open, int close, int n, List<String> result) {
        // finished: the string has 2n characters
        if (current.length() == 2 * n) {
            result.add(current);
            return;
        }
        // rule 1: we can add "(" if we haven't used all n
        if (open < n) {
            build(current + "(", open + 1, close, n, result);
        }
        // rule 2: we can add ")" only if something is waiting to be closed
        if (close < open) {
            build(current + ")", open, close + 1, n, result);
        }
    }
}
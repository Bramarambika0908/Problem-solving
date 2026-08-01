public class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int depth = 0; // track depth of parentheses

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (depth > 0) {
                    result.append(c);
                }
                depth++; // increase depth
            } else { // c == ')'
                depth--; // decrease depth first
                if (depth > 0) {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }

 
}

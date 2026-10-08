class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int openCount = 0;
        int start = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(') {
                openCount++;
            } else {
                openCount--;
            }

            if (openCount == 0) {
                // Found a primitive decomposition
                // Append the substring excluding the outermost parentheses
                result.append(s.substring(start + 1, i));
                start = i + 1;
            }
        }

        return result.toString();
    }
}
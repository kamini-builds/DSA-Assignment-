import java.util.Stack;

public class RemoveOutermostParentheses {

    public String removeOuterParentheses(String s) {

        StringBuilder result = new StringBuilder();
        int depth = 0;

        for (char ch : s.toCharArray()) {

            if (ch == '(') {

                if (depth > 0) {
                    result.append(ch);
                }

                depth++;

            } else {

                depth--;

                if (depth > 0) {
                    result.append(ch);
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        RemoveOutermostParentheses obj = new RemoveOutermostParentheses();
        String s = "(()())(())";

        System.out.println(obj.removeOuterParentheses(s));
    }
}
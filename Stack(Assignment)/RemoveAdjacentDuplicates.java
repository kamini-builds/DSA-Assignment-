import java.util.Stack;

public class RemoveAdjacentDuplicates {

    public String removeDuplicates(String s) {

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (!stack.isEmpty() && stack.peek() == ch) {
                stack.pop();
            } 
            else {
                stack.push(ch);
            }
        }

        StringBuilder result = new StringBuilder();

        for (char ch : stack) {
            result.append(ch);
        }

        return result.toString();
    }

    public static void main(String[] args) {

        RemoveAdjacentDuplicates obj = new RemoveAdjacentDuplicates();
        String s = "abbaca";

        System.out.println(obj.removeDuplicates(s));
    }
}
import java.util.Stack;

public class Balanced {
    public static void main(String[] args) {
        String[] str = {"({[]})","({[})", "((()))", "({)}"};
        
        for(String s : str) {
            System.out.println(s + " -> " + isBalanced(s));
        }
    }

    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Push opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // Handle closing brackets
            else {
                // If stack is empty → no matching opening
                if (stack.isEmpty()) {
                    return false;
                }

                char top = stack.pop();

                // Check matching pairs
                if (ch == ')' && top != '(') return false;
                if (ch == '}' && top != '{') return false;
                if (ch == ']' && top != '[') return false;
            }
        }

        // If stack is empty → all matched
        return stack.isEmpty();
    }
}
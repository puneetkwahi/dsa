package phase_three;

import java.util.Stack;

public class ValidParenthesis {

    public static void main(String[] args) {

        String s1 = "()";       // true
        String s2 = "()[]{}";   // true
        String s3 = "(]";        // false
        String s4 = "([)]";      // false
        String s5 = "{[]}";      // true

        System.out.println(validParenthesis(s1));
        System.out.println(validParenthesis(s2));
        System.out.println(validParenthesis(s3));
        System.out.println(validParenthesis(s4));
        System.out.println(validParenthesis(s5));
    }

    static boolean validParenthesis(String str) {

        Stack<Character> stack = new Stack<>();
        for (Character c : str.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == ']' && top != '[') return false;
                if (c == '}' && top != '{') return false;
            }
        }
        return true;
    }


}

package leetcode.dp;

import java.util.Stack;

/**
 * @author niwen <niwen@kuaishou.com>
 * Created on 2024-04-12
 */
public class validparenthesis_20 {
    boolean valid(char left, char right) {
        if ((left == '(' && right == ')')
                || (left == '[' && right == ']')
                || (left == '{' && right == '}'))
            return true;
        return false;
    }

    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (curr == '[' || curr == '(' || curr == '{') {
                stack.push(curr);
            } else {
                if ((!stack.isEmpty()) && valid(stack.peek(), curr)) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty() ? true:false;

    }
}

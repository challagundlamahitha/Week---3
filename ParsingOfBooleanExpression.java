
import java.util.*;

class ParsingOfBooleanExpression {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expression.toCharArray()) {

            if (ch == ')' ) {
                int trueCount = 0;
                int falseCount = 0;

                // Process values inside parentheses
                while (stack.peek() != '(') {
                    char value = stack.pop();

                    if (value == 't') {
                        trueCount++;
                    } else if (value == 'f') {
                        falseCount++;
                    }
                }

                // Remove '('
                stack.pop();

                // Remove operator
                char operator = stack.pop();

                char result;

                if (operator == '!') {
                    result = (trueCount == 1) ? 'f' : 't';
                } 
                else if (operator == '&') {
                    result = (falseCount > 0) ? 'f' : 't';
                } 
                else {
                    result = (trueCount > 0) ? 't' : 'f';
                }

                // Push evaluated result
                stack.push(result);
            } 
            else if (ch != ',') {
                stack.push(ch);
            }
        }

        return stack.pop() == 't';
    }
}

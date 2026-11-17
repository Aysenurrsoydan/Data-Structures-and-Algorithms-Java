package stack;

public class InfixToPostfix {

    public static int precedence(char operator) {

        if (operator == '*' || operator == '/') {
            return 2;
        }

        if (operator == '+' || operator == '-') {
            return 1;
        }

        return 0;
    }

    public static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' ||
               ch == '*' || ch == '/';
    }

    public static String convert(String infix) {

        LinkedListStack<Character> stack =
                new LinkedListStack<>();

        StringBuilder postfix = new StringBuilder();

        for (int i = 0; i < infix.length(); i++) {

            char ch = infix.charAt(i);

            if (Character.isWhitespace(ch)) {
                continue;
            }

            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            }

            else if (ch == '(') {
                stack.push(ch);
            }

            else if (ch == ')') {

                while (!stack.isEmpty() && stack.top() != '(') {
                    postfix.append(stack.pop());
                }

                if (!stack.isEmpty()) {
                    stack.pop();
                }
            }

            else if (isOperator(ch)) {

                while (!stack.isEmpty()
                        && stack.top() != '('
                        && precedence(ch) <= precedence(stack.top())) {

                    postfix.append(stack.pop());
                }

                stack.push(ch);
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop());
        }

        return postfix.toString();
    }

    public static void main(String[] args) {

        System.out.println(convert("a+b"));
        System.out.println(convert("a*b+c"));
        System.out.println(convert("a+b*c"));
        System.out.println(convert("a-(b+c)*d"));
    }
}
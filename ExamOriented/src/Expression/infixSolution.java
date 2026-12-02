package Expression;

import java.util.ArrayDeque;
import java.util.Deque;

public class infixSolution {


        private static boolean isOperator(char ch) {
            return ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '^';
        }

        public static String prefixToInfix(String prefix) {
            Deque<String> stack = new ArrayDeque<>();

            for (int i = prefix.length() - 1; i >= 0; i--) {
                char ch = prefix.charAt(i);

                if (Character.isWhitespace(ch)) {
                    continue;
                }

                if (Character.isLetterOrDigit(ch)) {
                    stack.push(String.valueOf(ch));
                } else if (isOperator(ch)) {
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Invalid prefix expression: " + prefix);
                    }
                    // Scanning right-to-left: first popped is LEFT operand, second popped is RIGHT operand
                    String left = stack.pop();
                    String right = stack.pop();
                    String combined = "(" + left + ch + right + ")";
                    stack.push(combined);
                }
            }

            if (stack.size() != 1) {
                throw new IllegalArgumentException("Invalid prefix expression: " + prefix);
            }

            return stack.pop();
        }

        public static void main(String[] args) {
            String[][] testCases = {
                    {"+a*bc", "(a+(b*c))"},
                    {"*+abc", "((a+b)*c)"},
                    {"-+a*b^-^cde+f*ghi", "((a+(b*(((c^d)-e)^(f+(g*h)))))-i)"},
                    {"*+xy-zw", "((x+y)*(z-w))"},
                    {"^a^bc", "(a^(b^c))"},
                    {"+2*34", "(2+(3*4))"}
            };

            for (int i = 0; i < testCases.length; i++) {
                String prefix = testCases[i][0];
                String expected = testCases[i][1];
                String actual = prefixToInfix(prefix);
                boolean passed = actual.equals(expected);

                System.out.printf(
                        "Test %d | Prefix: %-22s | Infix: %-42s | %s%n",
                        i + 1,
                        prefix,
                        actual,
                        passed ? "PASS" : "FAIL"
                );
            }
        }
}

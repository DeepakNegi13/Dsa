package Expression;

import java.util.Stack;

public class infixToPrefix {
    //reverse the prefix
    //then same as postfix
    //then again reverse the ans string again
    public static String infixToPrefix(String infix){
        String reversedInfix = reverseAndSwapParens(infix);
        String prefix = "";
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<reversedInfix.length();i++){
            char ch = reversedInfix.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if(Character.isLetterOrDigit(ch)) prefix += ch;
            else if (ch=='(') {
                st.push(ch);
            } else if (ch==')') {
                while (st.peek() != '(') prefix += st.pop();
                st.pop();
            }else {
                while (!st.isEmpty() && (precedence(st.peek())>precedence(ch) || (precedence(st.peek()) == precedence(ch) && ch!='^')  )){
                    prefix += st.pop();
                }
                st.push(ch);
            }
        }
        while (!st.isEmpty()){
            prefix += st.pop();
        }
        prefix = reverseAndSwapParens(prefix);
        return prefix;

    }
    public static int precedence(char operator){
        if(operator== '+') return 1;
        else if(operator== '-') return 1;
        else if(operator== '/') return 2;
        else if(operator== '*') return 2;
        else if(operator== '^') return 3;
        return 0;
    }
    private static String reverseAndSwapParens(String expr) {
        StringBuilder sb = new StringBuilder(expr.length());
        for (int i = expr.length() - 1; i >= 0; i--) {
            char ch = expr.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if (ch == '(') {
                sb.append(')');
            } else if (ch == ')') {
                sb.append('(');
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String[][] testCases = {
                {"a+b*c", "+a*bc"},
                {"(a+b)*c", "*+abc"},
                {"a+b*(c^d-e)^(f+g*h)-i", "-+a*b^-^cde+f*ghi"},
                {"(x+y)*(z-w)", "*+xy-zw"},
                {"a^b^c", "^a^bc"},          // Right-associative exponentiation
                {"2 + 3 * 4", "+2*34"}       // Handles spaces
        };

        for (int i = 0; i < testCases.length; i++) {
            String infix = testCases[i][0];
            String expected = testCases[i][1];
            String actual = infixToPrefix(infix);
            boolean passed = actual.equals(expected);

            System.out.printf(
                    "Test %d | Infix: %-25s | Prefix: %-22s | Expected: %-22s | %s%n",
                    i + 1,
                    infix,
                    actual,
                    expected,
                    passed ? "PASS" : "FAIL"
            );
        }
    }
}

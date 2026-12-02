package Expression;

import java.util.Stack;

public class postfixToInfix {
    //scan from left to right then
    //if char then push to stack
    //if operator then pop two elem left and right respectively
    //then make a string combine and combine (left + operator + right)
    //again push to stack;
    //after completing the iteration then pop
    public static String postfixToInfix(String postfix){
        String infix = "";
        Stack<String> st = new Stack<>();
        for(int i = 0;i<postfix.length();i++){
            char ch = postfix.charAt(i);
            if(Character.isWhitespace(ch)) continue;
            else if (Character.isLetterOrDigit(ch)) {
                st.push(ch+"");
            }else {
                String right = st.pop();
                String left = st.pop();
                String combine = String.valueOf('(' + left + ch + right + ')');
                st.push(combine);
            }
        }
        return st.pop();
    }
    public static void main(String[] args) {
        String[][] testCases = {
                {"abc*+", "(a+(b*c))"},
                {"ab+c*", "((a+b)*c)"},
                {"abcd^e-fgh*+^*+i-", "((a+(b*((c^d)-e)^(f+(g*h))))-i)"},
                {"xy+zw-*", "((x+y)*(z-w))"},
                {"abc^^", "(a^(b^c))"},
                {"234*+", "(2+(3*4))"}
        };

        for (int i = 0; i < testCases.length; i++) {
            String postfix = testCases[i][0];
            String expected = testCases[i][1];
            String actual = postfixToInfix(postfix);
            boolean passed = actual.equals(expected);

            System.out.printf(
                    "Test %d | Postfix: %-22s | Infix: %-42s | %s%n",
                    i + 1,
                    postfix,
                    actual,
                    passed ? "PASS" : "FAIL"
            );
        }
    }
}

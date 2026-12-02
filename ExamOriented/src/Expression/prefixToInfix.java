package Expression;

import java.util.Stack;

public class prefixToInfix {
    //scan from right to left then
    //if char then push to stack
    //if operator then pop two elem right and left respectively
    //then make a string combine and combine (left + operator + right)
    //again push to stack;
    //after completing the iteration then pop
    public static String prefixToInfix(String prefix){
        Stack<String> st = new Stack<>();
        for(int i = prefix.length()-1;i>=0;i--){
            char ch = prefix.charAt(i);
            if(Character.isWhitespace(ch)) continue;
            else if (Character.isLetterOrDigit(ch)) {
                st.push(ch+"");
            }else {
                String left = st.pop();
                String right = st.pop();

                String combine = String.valueOf('(' + left + ch + right + ')');
                st.push(combine);
            }
        }
        return st.pop();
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

package Expression;

import java.util.Stack;

public class infixToPostfix {
    //iterate from left to right
    // if character or letter then add to ans
    //if operator then check precedence
    //if precedence if greater then add to stack;
    //if precedence if lower  then pop to stack and add to ans untill the lower precendence term is in the top then
    // put the char to stack in which your iteration is running
    // then if char == ')' then again pop the operator untill '(' this is not comming;
    //
    public static int precedence(char operator){
        if(operator== '+') return 1;
        else if(operator== '-') return 1;
        else if(operator== '/') return 2;
        else if(operator== '*') return 2;
        else if(operator== '^') return 3;
        return 0;
    }
    public static String  infixToPostfix(String infix){
        String postfix = "";
        Stack<Character> st = new Stack<>();
        for(int i = 0;i<infix.length();i++){
            char ch = infix.charAt(i);
            if (Character.isWhitespace(ch)) {
                continue;
            }
            if(Character.isLetterOrDigit(ch)) postfix += ch;
            else if (ch=='(') {
                st.push(ch);
            } else if (ch==')') {
                while (st.peek() != '(') postfix += st.pop();
                st.pop();
            }else {
                while (!st.isEmpty() && (precedence(st.peek())>precedence(ch) || (precedence(st.peek()) == precedence(ch) && ch!='^')  )){
                    postfix += st.pop();
                }
                st.push(ch);
            }
        }
        while (!st.isEmpty()){
            postfix += st.pop();
        }
        return postfix;

    }

    public static void main(String[] args) {
        String[][] testCases = {
                {"a+b*c", "abc*+"},
                {"(a+b)*c", "ab+c*"},
                {"a+b*(c^d-e)^(f+g*h)-i", "abcd^e-fgh*+^*+i-"},
                {"(x+y)*(z-w)", "xy+zw-*"},
                {"a^b^c", "abc^^"},          // Right-associative exponentiation
                {"2 + 3 * 4", "234*+"}       // Handles spaces
        };

        for (int i = 0; i < testCases.length; i++) {
            String infix = testCases[i][0];
            String expected = testCases[i][1];
            String actual = infixToPostfix(infix);
            boolean passed = actual.equals(expected);

            System.out.printf(
                    "Test %d | Infix: %-25s | Postfix: %-22s | Expected: %-22s | %s%n",
                    i + 1,
                    infix,
                    actual,
                    expected,
                    passed ? "PASS" : "FAIL"
            );
        }
    }
}

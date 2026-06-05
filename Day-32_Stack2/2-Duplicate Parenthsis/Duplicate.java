import java.util.*;

public class Duplicate {
    public static boolean isDuplicate(String str) {
        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // closing
            if (ch == ')') {
                int count = 0;

                // OLD: while(s.pop() !='(')
                while (!s.isEmpty() && s.peek() != '(') { // NEW (safe check)
                    s.pop();  // NEW (separate pop)
                    count++;
                }

                // remove opening '('
                if (!s.isEmpty()) {
                    s.pop();  // NEW
                }

                if (count < 1) {
                    return true; // duplicate
                }

            } else {
                // opening + operands + operators
                s.push(ch);
            }
        }
        return false;
    }

    public static void main(String args[]) {
        String str = "((a+b))"; // true
        String str2 = "(a+b)";  // false

        System.out.println(isDuplicate(str));
        System.out.println(isDuplicate(str2));
    }
}
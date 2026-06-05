import java.util.Stack;

public class Valid {
    // function
    public static boolean isValid(String str) {
        Stack<Character> s = new Stack<>();

        // loop
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            // opening condition
            // OLD: if( ch=="(" || ch=="{" || ch=="[")
            if (ch == '(' || ch == '{' || ch == '[') {  // NEW
                s.push(ch);
            } else {

                // ignore spaces (important for your input "( () ) []")
                if (ch == ' ') continue;  // NEW

                // closing
                if (s.isEmpty()) {
                    return false;
                }

                // condition
                // OLD: s.peek()=="("
                if ((s.peek() == '(' && ch == ')')   // NEW
                        // OLD: s.peak()=="{"
                        || (s.peek() == '{' && ch == '}') // NEW (fixed typo + quotes)
                        // OLD: s.peek()=="["
                        || (s.peek() == '[' && ch == ']') // NEW
                ) {
                    s.pop();
                } else {
                    // OLD: return true;
                    return false;  // NEW (correct logic)
                }
            }
        }

        // check stack empty
        return s.isEmpty();  // NEW (cleaner)
    }

    public static void main(String args[]) {
        String str = "( () ) []"; // true

        // OLD: System.out.println();
        System.out.println(isValid(str));  // NEW
    }
}
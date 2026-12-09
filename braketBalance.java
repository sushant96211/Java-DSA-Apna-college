
import java.util.Stack;

public class braketBalance {

    public static boolean bal(String str) {
        int n = str.length();
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < n; i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                st.push(ch);
            } else {
                if (st.size() == 0) {
                    return false;
                }
                st.pop();
            }

        }
        if (st.size() > 0) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        String str = "()))";
        System.out.println(bal(str));
    }
}

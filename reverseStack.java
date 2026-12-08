
import java.util.Stack;

public class reverseStack {

    public static void dis(Stack<Integer> s) {
        if (s.size() == 0) {
            return;
        }
        int x = s.pop();
        dis(s);
        System.out.println(x);
        s.push(x);

    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        dis(st);
        System.out.println(st);
    }

}

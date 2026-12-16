
import java.util.Stack;

public class implementqueueusingStack2 {

    public class queue2 {

        Stack<Integer> st = new Stack<>();
        Stack<Integer> help = new Stack<>();

        void add(int val) {
            if (st.size() == 0) {
                st.push(val);
            } else {
                while (st.size() > 0) {
                    help.push(st.pop());
                }
                st.push(val);
                while (help.size() > 0) {
                    st.push(help.pop());
                }
            }
        }

        int remove() {
            int x = st.pop();
            return x;
        }

        int peek() {
            return st.peek();
        }

        void dis() {
            System.out.println(st);
        }
    }
}


import java.util.*;

public class implementqueueusingStack {

    public class queue1 {

        Stack<Integer> st = new Stack<>();
        Stack<Integer> help = new Stack<>();

        void add(int val) {
            st.push(val);
        }

        int remove() {
            while (st.size() > 1) {
                help.push(st.pop());
            }
            int x = st.pop();
            while (help.size() > 0) {
                st.push(help.pop());
            }
            return x;
        }

        int peek() {
            while (st.size() > 1) {
                help.push(st.pop());
            }
            int x = st.peek();
            while (help.size() > 0) {
                st.push(help.pop());
            }
            return x;
        }

        boolean isEmpty() {
            return st.isEmpty();
        }

        int size() {
            return st.size();
        }

        void dis() {

            while (st.size() > 0) {
                help.push(st.pop());
            }
            while (help.size() > 0) {
                int x = help.pop();
                System.out.println(x);
                st.push(x);
            }
        }
    }
}


import java.util.Stack;

public class minStack2 {

    Stack<Integer> st = new Stack<>();
    int min;

    public void push(int value) {
        if (st.size() == 0) {
            st.push(value);
            min = value;
        } else {
            if (value >= min) {
                st.push(value);
            } else {
                st.push(2 * value - min);
                min = value;
            }
        }
    }

    public void pop() {
        if (st.size() == 0) {
            return;
        }
        if (st.peek() >= min) {
            st.pop();
        } else {
            int old = 2 * min - st.peek();
            min = old;
            st.pop();
        }

    }

    public int top() {
        if (st.size() == 0) {
            return -1;
        }
        int q = st.peek();
        if (q >= min) {
            return q;
        } else {
            return min;
        }

    }

    public int getMin() {
        if (st.size() == 0) {
            return -1;
        }
        return min;

    }
}

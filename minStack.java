
import java.util.Stack;

public class minStack {

    Stack<Integer> st = new Stack<Integer>();
    Stack<Integer> help = new Stack<Integer>();

    public void push(int value) {
        if (st.size() == 0) {
            st.push(value);
            help.push(value);
        } else {
            st.push(value);
            if (value < help.peek()) {
                help.push(value); 
            }else {
                help.push(help.peek());
            }
        }
    }

    public void pop() {
        st.pop();
        help.pop();
    }

    public int top() {
        return st.peek();

    }

    public int getMin() {
        return help.peek();
    }
}

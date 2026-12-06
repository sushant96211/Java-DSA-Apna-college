
import java.util.LinkedList;
import java.util.Queue;

public class stackUsingQueue2 {

    Queue<Integer> q = new LinkedList<>();

    public MyStack() {

    }

    public void push(int x) {
        if (q.size() == 0) {
            q.add(x);
        } else {
            q.add(x);
            for (int i = 1; i <= q.size() - 1; i++) {
                q.add(q.remove());
            }
        }

    }

    public int pop() {
        int x = q.remove();
        return x;
    }

    public int top() {
        int x = q.peek();
        return x;
    }

    public boolean empty() {
        if (q.size() == 0) {
            return true;
        }
        return false;

    }
}

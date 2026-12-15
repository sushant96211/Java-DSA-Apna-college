
import java.util.*;

public class implementStackusingQueue {

    public class stack {

        Queue<Integer> q = new LinkedList<>();

        void push(int val) {
            q.add(val);
        }

        int pop() {
            for (int i = 1; i < q.size(); i++) {
                q.add(q.remove());
            }
            int x = q.remove();
            return x;
        }

        int peek() {
            for (int i = 1; i < q.size(); i++) {
                q.add(q.remove());
            }
            int x = q.peek();
            q.add(q.remove());
            return x;
        }

        boolean isEmpty() {
            if (q.size() == 0) {
                return true;
            }
            return false;
        }

    }

}


import java.util.*;

public class implementStackusingQueue2 {

    Queue<Integer> q = new LinkedList<>();

    void push(int val) {
        if (q.size() == 0) {
            q.add(val);
        } else {
            q.add(val);
            for (int i = 1; i < q.size(); i++) {
                q.add(q.remove());
            }
        }
    }

    int pop() {
        int x = q.remove();
        return x;
    }

    int peek() {
        return q.peek();
    }

    boolean isEmpty() {
        if (q.size() == 0) {
            return true;
        }
        return false;
    }

    void dis() {
        System.out.println(q);
    }
}
{
    
}

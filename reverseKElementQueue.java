
import java.util.*;

public class reverseKElementQueue {

    public Queue<Integer> reverseFirstK(Queue<Integer> q, int k) {
        Stack<Integer> st = new Stack<>();
        int n = 1;
        while (n <= k) {
            st.push(q.remove());
            n++;
        }
        while (st.size() > 0) {
            q.add(st.pop());
        }
        int x = q.size() - k;
        int i = 0;
        while (i < x) {
            q.add(q.remove());
            i++;
        }
        return q;
    }
}

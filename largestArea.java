
import java.util.Stack;

public class largestArea {

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int nes[] = new int[n];
        int pes[] = new int[n];
        nes[n - 1] = n;
        st.push(n - 1);
        for (int i = n - 2; i >= 0; i--) {
            while (st.size() > 0 && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if (st.size() == 0) {
                nes[i] = n;
            } else {
                nes[i] = st.peek();
            }
            st.push(i);
        }
        while (st.size() > 0) {
            st.pop();
        }
        pes[0] = -1;
        st.push(0);
        for (int i = 1; i <= n - 1; i++) {
            while (st.size() > 0 && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if (st.size() == 0) {
                pes[i] = -1;
            } else {
                pes[i] = st.peek();
            }
            st.push(i);
        }
        int max = 0;
        for (int i = 0; i < n; i++) {
            int area = heights[i] * (nes[i] - pes[i] - 1);
            max = Math.max(max, area);

        }
        return max;
    }

}

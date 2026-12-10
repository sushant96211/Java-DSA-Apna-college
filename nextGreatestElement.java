
import java.util.*;

public class nextGreatestElement {

    public ArrayList<Integer> nextLargerElement(int[] arr) {
        ArrayList<Integer> nums2 = new ArrayList<>();
        Stack<Integer> st = new Stack<>();
        int n = arr.length;
        nums2.add(-1);
        st.push(arr[n - 1]);
        for (int i = n - 2; i >= 0; i--) {
            while (st.size() > 0 && st.peek() <= arr[i]) {
                st.pop();
            }
            if (st.size() == 0) {
                nums2.add(-1);
            } else {
                nums2.add(st.peek());
            }
            st.push(arr[i]);
        }
        Collections.reverse(nums2);
        return nums2;
    }
}

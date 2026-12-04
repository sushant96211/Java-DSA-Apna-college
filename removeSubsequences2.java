
import java.util.*;

public class removeSubsequences2 {

    public static int[] rem(int arr[]) {
        Stack<Integer> st = new Stack<>();

        for (int num : arr) {
            if (!st.isEmpty() && st.peek() == num) {
                st.pop();
            } else {
                st.push(num);
            }
        }

        int res[] = new int[st.size()];

        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = st.pop();
        }

        return res;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 2, 3, 10, 10, 10,
            4, 4, 4, 5, 7, 7, 2};

        int res[] = rem(arr);

        for (int num : res) {
            System.out.print(num + " ");
        }
    }
}

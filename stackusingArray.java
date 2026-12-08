
import java.util.Scanner;

public class stackusingArray {

    public static class stack {

        int idx = 0;
        int arr[];

        public stack(int x) {
            arr = new int[x];
        }

        public boolean isEmpty() {
            if (idx == 0) {
                return true;
            }
            return false;

        }

        public boolean isFull() {
            if (idx == arr.length) {
                return true;
            }
            return false;

        }

        public void push(int x) {
            arr[idx++] = x;

        }

        public int pop() {
            int top = arr[idx - 1] = 0;
            idx--;
            return top;
        }

        public int peek() {
            if (idx == 0) {
                return -1;
            }
            return arr[idx - 1];

        }

        public int size() {
            return idx;

        }

        public void dis() {
            for (int i = 0; i < idx; i++) {
                System.out.println(arr[i]);
            }

        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size of stack:");
        int n = sc.nextInt();
        stack st = new stack(n);
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.dis();
        System.out.println(st.size());
        System.out.println();
        st.pop();
        st.dis();
        System.out.println(st.size());
        System.out.println();
        st.push(2);
        st.dis();
        System.out.println(st.size());
    }
}

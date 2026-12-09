
public class stackusingLinkedlist {

    public static class Node {

        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static class LLstack {

        Node head = null;
        int size = 0;

        void push(int x) {
            Node temp = new Node(x);
            temp.next = head;
            head = temp;
            size++;
        }

        int pop() {
            if (head == null) {
                System.out.println("stack is empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        int peek() {
            if (head == null) {
                System.out.println("stack is empty");
                return -1;
            }
            return head.val;
        }

        boolean isEmpty() {
            if (size == 0) {
                return true;
            }
            return false;
        }

        void disp(Node h) {
            if (h == null) {
                return;
            }
            disp(h.next);
            System.out.println(h.val);
        }

        void dis() {
            disp(head);
            System.out.println();
        }

        int size() {
            return size;
        }

    }

    public static void main(String[] args) {
        LLstack st = new LLstack();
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
        st.push(8);
        st.dis();
        System.out.println(st.size());
    }
}

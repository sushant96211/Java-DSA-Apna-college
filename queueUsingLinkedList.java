
public class queueUsingLinkedList {

    public static class Node {

        int val;
        Node next;

        Node(int val) {
            this.val = val;
        }
    }

    public static class queueL {

        Node head = null;
        Node tail = null;
        int size = 0;

        void add(int x) {
            Node temp = new Node(x);

            if (size == 0) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }

            size++;
        }

        int peek() {
            if (size == 0) {
                return -1;
            }
            return head.val;
        }

        int remove() {
            if (size == 0) {
                return -1;
            }

            int a = head.val;
            head = head.next;
            size--;

            if (size == 0) {
                tail = null;
            }

            return a;
        }

        void dis() {
            Node temp = head;
            while (temp != null) {
                System.out.println(temp.val);
                temp = temp.next;
            }
        }

        int Size() {
            return size;
        }

        boolean isEmpty() {
            if (size == 0) {
                return true;
            }
            return false;
        }
    }

    public static void main(String[] args) {
        queueL q = new queueL();
        q.add(5);
        q.add(10);
        q.add(15);
        System.out.println(q.Size());
        q.dis();
        q.remove();
        System.out.println();
        q.dis();
        System.out.println(q.Size());
    }
}

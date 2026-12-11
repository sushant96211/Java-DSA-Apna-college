
public class merge {

    public class ListNode {

        ListNode head;
        ListNode tail;
        int size = 0;
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }

        public ListNode rotateRight(ListNode head, int k) {
            if (head == null || head.next == null) {
                return head;
            }
            int n = 0;
            ListNode temp = head;
            while (temp != null) {
                temp = temp.next;
                n++;
            }
            k = k % n;
            if (k == 0) {
                return head;
            }
            ListNode slow = head;
            ListNode fast = head;
            for (int i = 0; i < k; i++) {
                fast = fast.next;
            }
            while (fast.next != null) {
                slow = slow.next;
                fast = fast.next;
            }
            ListNode newhead = slow.next;
            slow.next = null;
            fast.next = head;
            return newhead;
        }
    }
}

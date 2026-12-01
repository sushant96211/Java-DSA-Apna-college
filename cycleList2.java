
public class cycleList2 {

    public class ListNode {

        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        if (head == null || head.next == null) {
            return null;
        }
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                break;
            }
        }
        if (slow != fast) {
            return null;
        }
        ListNode temp = head;
        while (temp != slow) {
            slow = slow.next;
            temp = temp.next;
        }
        return slow;
    }
}

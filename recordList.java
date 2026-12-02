
public class recordList {

    public class ListNode {

        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
    }

    public ListNode mid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode rev(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode Next = head;
        while (curr != null) {
            Next = Next.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }
        return prev;
    }

    public void reorderList(ListNode head) {
        ListNode leftMiddle = mid(head);
        ListNode head2 = leftMiddle.next;
        leftMiddle.next = null;
        head2 = rev(head2);
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while (head != null && head2 != null) {
            temp.next = head;
            head = head.next;
            temp = temp.next;
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        if (head == null) {
            temp.next = head2;
        }
        if (head2 == null) {
            temp.next = head;
        }
        head = dummy.next;

    }
}

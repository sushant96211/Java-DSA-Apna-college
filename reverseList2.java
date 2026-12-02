
public class reverseList2 {

    public class ListNode {

        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
        }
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

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode temp = head;
        ListNode a = null;
        ListNode b = null;
        ListNode c = null;
        ListNode d = null;
        int pos = 1;
        while (temp != null) {
            if (pos == left - 1) {
                a = temp;
            }
            if (pos == left) {
                b = temp;
            }
            if (pos == right) {
                c = temp;
            }
            if (pos == right + 1) {
                d = temp;
            }
            pos++;
            temp = temp.next;
        }
        if (a != null) {
            a.next = null;
        }
        if (c != null) {
            c.next = null;
        }
        rev(b);
        if (a != null) {
            a.next = c;
        }
        b.next = d;
        if (a == null) {
            return c;
        }
        return head;
    }
}

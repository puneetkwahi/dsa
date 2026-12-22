package linklist;

import java.util.List;

class RemoveNthNodeFromEnd {
/*    static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head;
        ListNode slow = head;
        for(int i = 0; i < n; i++) {
            fast = fast.next;
        }
        while(fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        if(slow.next != null) {
            slow.next = slow.next.next;
        }
        System.out.println(" *** " + slow.val);
        return head;
    }*/

    static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast = head;
        ListNode slow = head;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        // If fast is null, we're removing the head
        if (fast == null) return head.next;

        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return head;
    }

    public static void main(String[] args) {
        ListNode list1 = buildList(new int[]{1, 2, 3, 4, 5});
        ListNode result = removeNthFromEnd(list1, 2);
        printList(result);  // 1 → 2 → 3 → 5

        ListNode list2 = buildList(new int[]{1});
        ListNode result2 = removeNthFromEnd(list2, 1);
        printList(result2);  // (empty)

        ListNode list3 = buildList(new int[]{1, 2});
        ListNode result3 = removeNthFromEnd(list3, 1);
        printList(result3);  // 1
    }

    static ListNode buildList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int val : arr) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder("---");
        while (head != null) {
            sb.append(head.val).append(" → ");
            head = head.next;
        }
        sb.append("null");
        System.out.println(sb);
    }
}

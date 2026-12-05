package linklist;

import java.util.HashSet;
import java.util.Set;

public class LinkListCycle {
    int val;
    LinkListCycle next;

    LinkListCycle(int val) {
        this.val = val;
    }

    public static void main(String[] args) {
        // Test 1: no cycle
        LinkListCycle head1 = buildList(new int[]{1, 2, 3, 4});
     //   System.out.println(hasCycle(head1)); // false

        // Test 2: cycle (4 points back to 2)
        LinkListCycle head2 = buildList(new int[]{1, 2, 3, 4});
        LinkListCycle temp = head2.next; // node 2
        LinkListCycle last = head2;
        while (last.next != null) last = last.next; // reach node 4
        last.next = temp; // 4 → 2 (creates cycle)
       // System.out.println(hasCycle(head2)); // true
        System.out.println(hasCycleOptimized(head1)); // false
        System.out.println(hasCycleOptimized(head2)); // true
    }

    static LinkListCycle buildList(int[] arr) {
        LinkListCycle dummy = new LinkListCycle(0);
        LinkListCycle curr = dummy;
        for (int val : arr) {
            curr.next = new LinkListCycle(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    static boolean hasCycle(LinkListCycle head) {
        LinkListCycle curr = head;
        Set<LinkListCycle> set = new HashSet<>();
        while (curr != null) {
            if (set.contains(curr)) {
                return true;
            }
            curr = curr.next;
            set.add(curr);
        }
        return false;
    }

    static boolean hasCycleOptimized(LinkListCycle head) {
        //{1, 2, 3, 4}; //meet at 2
        LinkListCycle slow = head; //1
        LinkListCycle fast = head;//3
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }
}




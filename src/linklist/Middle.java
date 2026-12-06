package linklist;

class Middle {
    int val;
    Middle next;

    Middle(int val) {
        this.val = val;
    }


    static Middle buildList(int[] arr) {
        Middle dummy = new Middle(0);
        Middle curr = dummy;
        for (int val : arr) {
            curr.next = new Middle(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    static void printList(Middle head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " → " : ""));
            head = head.next;
        }
        System.out.println();
    }

    static Middle middleNode(Middle head) {
        int len = 0;
        Middle curr = head;
        while (curr != null) {
            len++;
            curr = curr.next;
        }
        int mid = len / 2;
        int k = 0;
        while (k != mid) {
            head = head.next;
            k++;
        }
        return head;
    }

    static Middle middleNodeTwoPointer(Middle head) {
        Middle slow = head;
        Middle fast = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

    public static void main(String[] args) {
        // Test
        Middle list1 = buildList(new int[]{1, 2, 3, 4, 5});
        Middle list2 = buildList(new int[]{1, 2, 3, 4, 5, 6});
        System.out.println(middleNode(list1).val);  // 3
        System.out.println(middleNode(list2).val);  // 4
        System.out.println(middleNodeTwoPointer(list1).val);  // 3
        System.out.println(middleNodeTwoPointer(list2).val);  // 4
    }
}
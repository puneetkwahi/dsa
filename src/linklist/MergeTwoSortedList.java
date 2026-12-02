
public class MergeTwoSortedList {
    int val;
    MergeTwoSortedList next;

    MergeTwoSortedList() {
    }

    MergeTwoSortedList(int val) {
        this.val = val;
    }

    public MergeTwoSortedList buildList(int[] arr) {
        MergeTwoSortedList dummy = new MergeTwoSortedList(0);
        MergeTwoSortedList curr = dummy;
        for (int val : arr) {
            curr.next = new MergeTwoSortedList(val);
            curr = curr.next;
        }
        return dummy.next;
    }

    public void printList(MergeTwoSortedList node) {
        while (node != null) {
            System.out.print(node.val + " → ");
            node = node.next;
        }
        System.out.println("null");
    }

    public MergeTwoSortedList mergeTwoLists(MergeTwoSortedList list1, MergeTwoSortedList list2) {
        MergeTwoSortedList list3 = new MergeTwoSortedList(0);
        MergeTwoSortedList curr = list3;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1;
                list1 = list1.next;

            } else {
                curr.next = list2;
                list2 = list2.next;
            }
            curr = curr.next;
        }
        if (list1 != null) curr.next = list1;
        else curr.next = list2;
        return list3.next;
    }

    public static void main(String[] args) {
        MergeTwoSortedList ml = new MergeTwoSortedList();
        MergeTwoSortedList list1 = ml.buildList(new int[]{1, 3, 5});
        MergeTwoSortedList list2 = ml.buildList(new int[]{2, 4, 6});
        MergeTwoSortedList merged = ml.mergeTwoLists(list1, list2);
        ml.printList(merged);
        // Expected: 1 → 2 → 3 → 4 → 5 → 6 → null
    }
}

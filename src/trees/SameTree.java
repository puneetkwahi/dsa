package trees;

import java.util.*;

class SameTree {
    int val;
    SameTree left;
    SameTree right;

    SameTree(int val) {
        this.val = val;
    }

    static boolean isSameTree(SameTree p, SameTree q) {
        if (p == null && q == null) return true;   // both empty = same
        if (p == null || q == null) return false;  // one empty, one not = different
        if (p.val != q.val) {
            return false;
        }
        if (!isSameTree(p.left, q.left)) return false;
        else if (!isSameTree(p.right, q.right)) return false;
        else
            return true;
    }

    static SameTree buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;
        SameTree root = new SameTree(arr[0]);
        Queue<SameTree> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length) {
            SameTree curr = queue.poll();
            if (i < arr.length && arr[i] != null) {
                curr.left = new SameTree(arr[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                curr.right = new SameTree(arr[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        SameTree p1 = buildTree(new Integer[]{1, 2, 3});
        SameTree q1 = buildTree(new Integer[]{1, 2, 3});
        System.out.println("Test 1: " + isSameTree(p1, q1)); // true

        SameTree p2 = buildTree(new Integer[]{1, 2, null});
        SameTree q2 = buildTree(new Integer[]{1, null, 2});
        System.out.println("Test 2: " + isSameTree(p2, q2)); // false

        SameTree p3 = buildTree(new Integer[]{1, 2, 1});
        SameTree q3 = buildTree(new Integer[]{1, 1, 2});
        System.out.println("Test 3: " + isSameTree(p3, q3)); // false
    }
}

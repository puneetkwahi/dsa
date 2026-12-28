package trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class KthSmallestBST {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int v) {
            val = v;
        }

        TreeNode(int v, TreeNode l, TreeNode r) {
            val = v;
            left = l;
            right = r;
        }
    }

    static void inOrder(TreeNode root, List<Integer> list) {
        if(root == null) return;
        inOrder(root.left, list);
        list.add(root.val);
        inOrder(root.right, list);
    }

    public static int kthSmallest(TreeNode root, int k) {
        if (root == null) return 0;
        List<Integer> list = new ArrayList<>();
        inOrder(root, list);
        return list.get(k-1);
    }

    public static void main(String[] args) {
        //        5
        //       / \
        //      3   6
        //     / \
        //    2   4
        //   /
        //  1
        TreeNode t1 = new TreeNode(5,
                new TreeNode(3,
                        new TreeNode(2, new TreeNode(1), null),
                        new TreeNode(4)),
                new TreeNode(6)
        );

        System.out.println("Test 1: " + kthSmallest(t1, 1)); // 1
        System.out.println("Test 2: " + kthSmallest(t1, 3)); // 3
        System.out.println("Test 3: " + kthSmallest(t1, 4)); // 4
        System.out.println("Test 4: " + kthSmallest(t1, 6)); // 6

        // Test 5: simple tree
        TreeNode t2 = new TreeNode(1, null, new TreeNode(2));
        System.out.println("Test 5: " + kthSmallest(t2, 2)); // 2
    }
}

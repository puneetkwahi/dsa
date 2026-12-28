package trees;

import com.sun.source.tree.Tree;

import java.util.*;

public class RightSideView {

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

    // --- Solve here ---
    public static List<Integer> rightSideView(TreeNode root) {
        if (root == null) return null;
        List<Integer> list = new ArrayList<>();
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node != null) {

                    if (node.right != null) {
                        queue.add(node.right);
                        list.add(node.val);
                     //   list.add(node.right.val);
                    }
                    if (node.left != null && node.right == null) {
                        queue.add(node.left);
                        list.add(node.val);
                    //    list.add(node.left.val);
                    }
                }

            }
        }
        return list;
    }

    public static void main(String[] args) {
        // Test 1
        //        1
        //       / \
        //      2   3
        //       \   \
        //        5   4
        TreeNode t1 = new TreeNode(1, new TreeNode(2, null, new TreeNode(5)), new TreeNode(3, null, new TreeNode(4)));
        System.out.println("Test 1: " + rightSideView(t1)); // [1, 3, 4]

        // Test 2: left-heavy
        //      1
        //     /
        //    2
        //   /
        //  3
        TreeNode t2 = new TreeNode(1);
        t2.left = new TreeNode(2);
        t2.left.left = new TreeNode(3);
        System.out.println("Test 2: " + rightSideView(t2)); // [1, 2, 3]

        // Test 3: single node
        System.out.println("Test 3: " + rightSideView(new TreeNode(1))); // [1]

        // Test 4: null
        System.out.println("Test 4: " + rightSideView(null)); // []
    }
}

package trees;

import java.util.*;

public class ZigzagTraversal {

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

    public static List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        //even level -> left to right
        //odd level -> reverse list
        if (root == null) return null;

        List<List<Integer>> result = new ArrayList<>();
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.add(root);

        int counter = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> levelList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node != null) {
                    levelList.add(node.val);
                    if (node.left != null) {
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
            }
            if (counter % 2 != 0) {
                Collections.reverse(levelList);
            }
            result.add(levelList);
            counter++;
        }
        return result;
    }

    public static void main(String[] args) {
        // Test 1
        TreeNode t1 = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7))
        );
        System.out.println("Test 1: " + zigzagLevelOrder(t1)); // [[3], [20, 9], [15, 7]]

        // Test 2
        TreeNode t2 = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3, null, new TreeNode(6))
        );
        System.out.println("Test 2: " + zigzagLevelOrder(t2)); // [[1], [3, 2], [4, 5, 6]]

        // Test 3: single node
        System.out.println("Test 3: " + zigzagLevelOrder(new TreeNode(1))); // [[1]]

        // Test 4: null
        System.out.println("Test 4: " + zigzagLevelOrder(null)); // []
    }
}

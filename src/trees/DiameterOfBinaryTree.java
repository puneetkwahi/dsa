package trees;

public class DiameterOfBinaryTree {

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

    static int maxDiameter = 0;

    static int getHeight(TreeNode root) {
        if (root == null) return 0;
        int left = getHeight(root.left);
        int right = getHeight(root.right);
        maxDiameter = Math.max(maxDiameter, left + right);
        return 1 + Math.max(left, right);
    }

    public static int diameter(TreeNode root) {
        maxDiameter = 0;
        if (root == null) return 0;
        getHeight(root);
        return maxDiameter;
    }

    public static void main(String[] args) {
        // Test 1
        TreeNode t1 = new TreeNode(1,
                new TreeNode(2, new TreeNode(4), new TreeNode(5)),
                new TreeNode(3)
        );
        System.out.println("Test 1: " + diameter(t1)); // 3

        // Test 2: path not through root
        TreeNode t2 = new TreeNode(1,
                new TreeNode(2,
                        new TreeNode(4, new TreeNode(6), null),
                        new TreeNode(5, null, new TreeNode(7))),
                new TreeNode(3)
        );
        System.out.println("Test 2: " + diameter(t2)); // 4

        // Test 3: single node
        System.out.println("Test 3: " + diameter(new TreeNode(1))); // 0

        // Test 4: null
        System.out.println("Test 4: " + diameter(null)); // 0
    }
}

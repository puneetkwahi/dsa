package trees;

class BalancedTree {
    int val;
    BalancedTree left;
    BalancedTree right;

    BalancedTree(int v) {
        val = v;
    }

    BalancedTree(int v, BalancedTree l, BalancedTree r) {
        val = v;
        left = l;
        right = r;
    }

    static int getHeight(BalancedTree root) {
        if (root == null) return 0;
        int left = getHeight(root.left);
        int right = getHeight(root.right);
        int result = 1 + Math.max(left, right);
        System.out.println(result);
        System.out.println("--------------");
        return result;
    }

    public static boolean isBalanced(BalancedTree root) {
        System.out.println("========= START =========");
        if (root == null) return true;
        System.out.println("**** calculating left *****");
        int left = getHeight(root.left);
        System.out.println("**** calculating right *****");
        int right = getHeight(root.right);
        boolean thisBalanced = Math.abs(right - left) <= 1;
        boolean leftBalanced = isBalanced(root.left);
        boolean rightBalanced = isBalanced(root.right);

        return thisBalanced && leftBalanced && rightBalanced;
    }

    // --- Runner ---
    public static void main(String[] args) {
        // Test 1: balanced
        //        3
        //       / \
        //      9   20
        //         /  \
        //        15   7
        BalancedTree t1 = new BalancedTree(3,
                new BalancedTree(9),
                new BalancedTree(20, new BalancedTree(15), new BalancedTree(7))
        );
        System.out.println("Test 1: " + isBalanced(t1)); // true

        // Test 2: unbalanced (left-heavy)
        //        1
        //       / \
        //      2   2
        //     / \
        //    3   3
        //   / \
        //  4   4
        BalancedTree t2 = new BalancedTree(1,
                new BalancedTree(2,
                        new BalancedTree(3, new BalancedTree(4), new BalancedTree(4)),
                        new BalancedTree(3)),
                new BalancedTree(2)
        );
        System.out.println("Test 2: " + isBalanced(t2)); // false

        // Test 3: empty tree
        System.out.println("Test 3: " + isBalanced(null)); // true

        // Test 4: single node
        System.out.println("Test 4: " + isBalanced(new BalancedTree(1))); // true

        // Test 5: just barely unbalanced
        //    1
        //   /
        //  2
        //   \
        //    3
        BalancedTree t5 = new BalancedTree(1);
        t5.left = new BalancedTree(2);
        t5.left.right = new BalancedTree(3);
        System.out.println("Test 5: " + isBalanced(t5)); // false
    }
}
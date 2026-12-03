package trees;

import java.util.*;

class LowestCommonAncestor {
    int val;
    LowestCommonAncestor left;
    LowestCommonAncestor right;

    LowestCommonAncestor(int val) {
        this.val = val;
    }

    static LowestCommonAncestor lca(LowestCommonAncestor root, int p, int q) {
        if(root == null) return null;
        Queue<LowestCommonAncestor> queue = new LinkedList<>();
        queue.add(root);
        if (p > q) { int temp = p; p = q; q = temp; }
        while (!queue.isEmpty()) {
            LowestCommonAncestor level = queue.poll();
            if(p <= level.val && q >= level.val) return level;
            else if(p <= level.val && q <= level.val) queue.add(level.left);
            else queue.add(level.right);
        }
        /* to avoid warning
        if (p < level.val && q < level.val) queue.add(level.left);
        else if (p > level.val && q > level.val) queue.add(level.right);
        else return level;
         */
        return null;
    }

    static LowestCommonAncestor buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;
        LowestCommonAncestor root = new LowestCommonAncestor(arr[0]);
        Queue<LowestCommonAncestor> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length) {
            LowestCommonAncestor curr = queue.poll();
            if (i < arr.length && arr[i] != null) {
                curr.left = new LowestCommonAncestor(arr[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                curr.right = new LowestCommonAncestor(arr[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        LowestCommonAncestor root = buildTree(new Integer[]{6, 2, 8, 0, 4, 7, 9, null, null, 3, 5});

        System.out.println("LCA(2,8): " + lca(root, 2, 8).val);  // 6
        System.out.println("LCA(2,4): " + lca(root, 2, 4).val);  // 2
        System.out.println("LCA(3,5): " + lca(root, 3, 5).val);  // 4
    }
}

package trees;

import java.util.*;

class MaxDepth {
    int val;
    MaxDepth left;
    MaxDepth right;

    MaxDepth(int val) {
        this.val = val;
    }

    static int maxDepth(MaxDepth root) {

        if (root == null) return 0;
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        return 1 + Math.max(left, right);
    }

    static int maxDepth = 0;

    static int maxDepth2(MaxDepth root, int len) {


        if (root == null) {
            return 0;
        }
        len++;

        maxDepth = Math.max(maxDepth, len);
        maxDepth2(root.left, len);
        maxDepth2(root.right, len);

        return maxDepth;
    }

    static MaxDepth buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;
        MaxDepth root = new MaxDepth(arr[0]);
        Queue<MaxDepth> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length) {
            MaxDepth curr = queue.poll();
            if (i < arr.length && arr[i] != null) {
                curr.left = new MaxDepth(arr[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                curr.right = new MaxDepth(arr[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        MaxDepth root = buildTree(new Integer[]{3, 9, 20, null, null, 15, 7});
        System.out.println("Max Depth: " + maxDepth(root));
        System.out.println("Max Depth: " + maxDepth2(root, 0));
    }
}

package trees;

import java.util.*;

class ValidateBST {
    int val;
    ValidateBST left;
    ValidateBST right;

    ValidateBST(int val) {
        this.val = val;
    }

    static boolean validate(ValidateBST root, Integer min, Integer max) {
        if(root == null) return true;
        if((root.left.val >= root.val || root.val >= min) && (root.right.val < root.val || root.val < max)) {
            return false;
        }
        if(!validate(root, Integer.MIN_VALUE, Integer.MAX_VALUE)) return false;
        return true;
    }

    static boolean isValidBST(ValidateBST root) {
        if(root == null) return true;
        if(!validate(root, Integer.MIN_VALUE, Integer.MAX_VALUE)) return false;

        return true;
    }

   /* static boolean isValidBST(ValidateBST root) {
        if(root == null) return true;

        Queue<ValidateBST> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            ValidateBST level = queue.poll();
            if(level.left.val > level.val)
            {
                queue.add(level.left);
                return false;
            }
            if(level.right.val < level.val) {
                queue.add(level.right);
                return false;
            }
        }
        return true;
    }*/

    static ValidateBST buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;
        ValidateBST root = new ValidateBST(arr[0]);
        Queue<ValidateBST> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length) {
            ValidateBST curr = queue.poll();
            if (i < arr.length && arr[i] != null) {
                curr.left = new ValidateBST(arr[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                curr.right = new ValidateBST(arr[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        ValidateBST t1 = buildTree(new Integer[]{2, 1, 3});
        System.out.println("Test 1: " + isValidBST(t1)); // true

        ValidateBST t2 = buildTree(new Integer[]{5, 1, 4, null, null, 3, 6});
        System.out.println("Test 2: " + isValidBST(t2)); // false (4 is right child of 5 but 4 < 5)

        ValidateBST t3 = buildTree(new Integer[]{5, 3, 7, 1, 6});
        System.out.println("Test 3: " + isValidBST(t3)); // false (6 is in left subtree of 5)
    }
}
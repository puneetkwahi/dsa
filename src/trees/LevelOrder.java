package trees;

import java.util.*;

class LevelOrder {
    int val;
    LevelOrder left;
    LevelOrder right;


    LevelOrder(int val) {
        this.val = val;
    }

    static List<List<Integer>> levelOrder(LevelOrder root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<LevelOrder> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            List<Integer> list = new ArrayList<>();
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                LevelOrder level = queue.poll();
                list.add(level.val);
                if (level.left != null) {
                    queue.add(level.left);
                }
                if (level.right != null) {
                    queue.add(level.right);
                }
            }

            result.add(list);
        }
        return result;
    }

    static LevelOrder buildTree(Integer[] arr) {
        if (arr.length == 0 || arr[0] == null) return null;
        LevelOrder root = new LevelOrder(arr[0]);
        Queue<LevelOrder> queue = new LinkedList<>();
        queue.add(root);
        int i = 1;
        while (i < arr.length) {
            LevelOrder curr = queue.poll();
            if (i < arr.length && arr[i] != null) {
                curr.left = new LevelOrder(arr[i]);
                queue.add(curr.left);
            }
            i++;
            if (i < arr.length && arr[i] != null) {
                curr.right = new LevelOrder(arr[i]);
                queue.add(curr.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        LevelOrder root = buildTree(new Integer[]{3, 9, 20, null, null, 15, 7});
        System.out.println(levelOrder(root));
        // Expected: [[3], [9, 20], [15, 7]]
    }
}
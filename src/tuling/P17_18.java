package tuling;

import common.TreeNode;
import javafx.util.Pair;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * 求二叉树的最小深度
 * 求二叉树的右视图
 *
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */

public class P17_18 {
    public static void main(String[] args) {
        P17_18 p = new P17_18();
//           3
//          /  \
//          9   20
//             /  \
//           15    7
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        TreeNode treeNode20 = new TreeNode(20);
        root.right = treeNode20;
        treeNode20.left = new TreeNode(15);
        treeNode20.right = new TreeNode(7);
        System.out.println(p.deep(root));
        System.out.println(p.deep1(root));
        System.out.println(p.rightView(root));
        System.out.println(p.rightViewBFS(root));
        System.out.println(p.rightViewBFS1(root));
    }

    /**
     * 深度优先算法DFS
     * 求深度
     *
     * @param root
     * @return
     */
    private int deep(TreeNode root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        int min = Integer.MAX_VALUE;
        if (root.left != null) {
            min = Math.min(deep(root.left), min);
        }
        if (root.right != null) {
            min = Math.min(deep(root.right), min);
        }
        return min + 1;
    }

    /**
     * 广度优先BFS
     *
     * @param root
     * @return
     */
    private int deep1(TreeNode root) {
        if (root == null) {
            return 0;
        }
        // 定义一个队列记录节点及深度
        Queue queue = new LinkedList<Pair<TreeNode, Integer>>();
        queue.offer(new Pair<>(root, 1));
        while (!queue.isEmpty()) {
            Pair<TreeNode, Integer> pair = (Pair<TreeNode, Integer>) queue.poll();
            TreeNode treeNode = pair.getKey();
            Integer deep = pair.getValue();
            if (treeNode.right == null && treeNode.left == null) {
                return deep;
            }
            if (treeNode.left != null) {
                queue.offer(new Pair<TreeNode, Integer>(treeNode.left, deep + 1));
            }
            if (treeNode.right != null) {
                queue.offer(new Pair<TreeNode, Integer>(treeNode.right, deep + 1));
            }
        }
        return 0;
    }

    /**
     * 二叉树的右视图 深度优先DFS
     * 可以发现遍历的节点深度和视图列表中的元素个数是相同的
     *
     * @param root
     * @return
     */
    private List<Integer> rightView(TreeNode root) {
        ArrayList<Integer> res = new ArrayList<>();
        DFS(root, 0, res);
        return res;
    }

    private void DFS(TreeNode root, Integer deep, ArrayList<Integer> res) {
        if (deep == res.size()) {
            res.add(root.val);
        }
        // 求左视图时先递归左边
        if (root.right != null) {
            DFS(root.right, deep + 1, res);
        }
        if (root.left != null) {
            DFS(root.left, deep + 1, res);
        }
    }

    /**
     * 二叉树的右视图 广度优先BFS
     * 一层一层遍历,每层的第一个节点就是右视图
     *
     * @param root
     * @return
     */
    private List<Integer> rightViewBFS1(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        ArrayList<Integer> res = new ArrayList<>();
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.right != null) {
                    queue.offer(node.right);
                }
                if (node.left != null) {
                    queue.offer(node.left);
                }
                // 队列里存的是每一层的所有节点,所以第一个就是右节点.请尝试左节点先入对,还有求左视图
                if (i == 0) {
                    res.add(node.val);
                }
            }
        }
        return res;
    }

    private List<Integer> rightViewBFS(TreeNode root) {
        LinkedList<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        ArrayList<Integer> res = new ArrayList<>();
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
                // 队列里存的是每一层的所有节点,所以第一个就是右节点.请尝试左节点先入对,还有求左视图
                if (i == size - 1) {
                    res.add(node.val);
                }
            }
        }
        return res;
    }
}

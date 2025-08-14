package tuling;

import common.TreeNode;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * 二叉树的遍历
 *
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */

public class P22 {

    public static void main(String[] args) {
        P22 p = new P22();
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
//        p.rootRecursive(root);
//        p.middleRecursive(root);
//        p.backRecursive(root);
//        ArrayList<Integer> list = new ArrayList<>();
//        p.levelRecursive(root, 1, list);
//        System.out.println(list.stream().filter(Objects::nonNull).collect(Collectors.toList()));
//        p.preIteration(root);
//        p.midIteration(root);
//        p.endIteration(root);
        p.levelIteration(root);
    }

    /**
     * 递归方式前序遍历
     * 递归使用了虚拟的栈
     * 3 9 20 15 7
     */
    void preRecursive(TreeNode root) {
        if (root == null) {
            return;
        }
        System.out.println(root.val);
        preRecursive(root.left);
        preRecursive(root.right);
    }

    /**
     * 递归方式中序遍历
     * 递归使用了虚拟的栈
     * 9 3 15 20 7
     */
    void middleRecursive(TreeNode root) {
        if (root == null) {
            return;
        }
        middleRecursive(root.left);
        System.out.println(root.val);
        middleRecursive(root.right);
    }

    /**
     * 递归方式后序遍历
     * 递归使用了虚拟的栈
     * 9 15 7 20 3
     */
    void endRecursive(TreeNode root) {
        if (root == null) {
            return;
        }
        endRecursive(root.left);
        endRecursive(root.right);
        System.out.println(root.val);
    }

    /**
     * 递归方式层序遍历,设定root节点在list中下标为1,左子节点的下标是当前节点下标的2倍
     * 递归使用了虚拟的栈
     * 3 9 20 15 7
     */
    void levelRecursive(TreeNode root, int i, ArrayList list) {
        if (root == null) {
            return;
        }
        int size = list.size();
        if (size <= i) {
            for (int j = size; j <= i; j++) {
                list.add(j, null);
            }
        }
        list.set(i, root.val);
        levelRecursive(root.left, 2 * i, list);
        levelRecursive(root.right, 2 * i + 1, list);
    }

    /**
     * 迭代方式前序遍历
     * 递归相当于使用了虚拟的栈,迭代就是把栈真实的应用出来
     *
     * @param root 3 9 20 15 7
     */
    void preIteration(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode pop = stack.pop();
            System.out.println(pop.val);
            if (pop.right != null) {
                stack.push(pop.right);
            }
            //左边要在栈顶
            if (pop.left != null) {
                stack.push(pop.left);
            }
        }
    }

    /**
     * 迭代方式中序遍历
     * 递归相当于使用了虚拟的栈,迭代就是把栈真实的应用出来
     *
     * @param root 9 3 15 20 7
     */
    void midIteration(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        while (!stack.isEmpty() || root != null) {
            //如果当前节点不为空,先压入跟节点再压入左节点
            if (root != null) {
                stack.push(root);
                root = root.left;
            } else {
                //如果当前节点为空,取出栈顶元素并打印
                TreeNode pop = stack.pop();
                System.out.println(pop.val);
                root = pop.right;

            }
        }
    }

    /**
     * 迭代方式后序遍历 左-右-根
     * 递归相当于使用了虚拟的栈,迭代就是把栈真实的应用出来
     *
     * @param root 9 15 7 20 3
     */
    void endIteration(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        // 记录上一次打印的值
        TreeNode pre = null;
        while (!stack.isEmpty() || root != null) {
            // 左边子节点全部入栈
            while (root != null) {
                stack.push(root);
                root = root.left;
            }
            // 栈顶取出最左子节点
            TreeNode pop = stack.pop();
            // 如果最左子节点还有右子节点,先压当前根节点再压右子节点
            if (pop.right != null && pop.right != pre) {
                stack.push(pop);
                root = pop.right;
            } else {
                // 没有右子节点
                System.out.println(pop.val);
                pre = pop;
            }
        }
    }

    /**
     * 迭代方式层序遍历,使用队列先进先出
     *
     */
    void levelIteration(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<TreeNode>();
        q.offer(root);
        while (!q.isEmpty()) {
            TreeNode poll = q.poll();
            if (poll != null) {
                System.out.println(poll.val);
                q.offer(poll.left);
                q.offer(poll.right);
            }
        }
    }
}

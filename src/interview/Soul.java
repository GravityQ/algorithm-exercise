package interview;

import common.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * soul二面\字节二面、层序便利二叉树
 * 对二叉树进行z字形扫描
 *
 * @author 齐军林
 * @date 2021/12/7 8:01 下午
 */
public class Soul {

    public static void main(String[] args) {
        TreeNode node1 = new TreeNode(1);
        TreeNode node2 = new TreeNode(2);
        TreeNode node3 = new TreeNode(3);
        TreeNode node4 = new TreeNode(4);
        TreeNode node5 = new TreeNode(5);
        TreeNode node6 = new TreeNode(6);
        TreeNode node7 = new TreeNode(7);
        TreeNode node8 = new TreeNode(8);
        TreeNode node9 = new TreeNode(9);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node3.left = node6;
        node3.right = node7;
        node4.left = node8;
        node4.right = node9;
        Soul soul = new Soul();
        System.out.println(soul.zigzagLevelOrder(node1));
        System.out.println(soul.levelOrder(node1));

    }

    /**
     * 字节二面、二叉树的层序遍历
     * 使用两个队列也可以实现、或者记录每一层的数量
     * @param root TreeNode类
     * @return int整型ArrayList<ArrayList <>>
     */
    public ArrayList<ArrayList<Integer>> levelOrder(TreeNode root) {
        // write code here
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        LinkedBlockingQueue<TreeNode> queue = new LinkedBlockingQueue<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            ArrayList<Integer> list1 = new ArrayList<>();
            LinkedBlockingQueue<TreeNode> next = new LinkedBlockingQueue<>();
            while (!queue.isEmpty()) {
                TreeNode poll = queue.poll();
                list1.add(poll.val);
                if (poll.left != null) {
                    next.offer(poll.left);
                }
                if (poll.right != null) {
                    next.offer(poll.right);
                }
            }
            res.add(list1);
            queue = next;
        }
        return res;
    }

    /**
     * soul二面
     * 先层序遍历
     *
     * @param root
     * @return
     */
    public ArrayList<ArrayList<Integer>> zigzagLevelOrder(TreeNode root) {

        // write code here
        ArrayList<ArrayList<Integer>> resList = new ArrayList<>();
        if (root == null) {
            return resList;
        }
        Queue<TreeNode> queue = new LinkedList();
        queue.offer(root);
        int num = 1;
        while (!queue.isEmpty()) {
            ArrayList<Integer> list = new ArrayList<>();
            int next = 0;
            for (int i = 0; i < num; i++) {
                TreeNode poll = queue.poll();
                list.add(poll.val);
                if (poll.left != null) {
                    queue.offer(poll.left);
                    next++;
                }
                if (poll.right != null) {
                    queue.offer(poll.right);
                    next++;
                }
            }
            num = next;
            resList.add(list);
        }
        for (int i = 0; i < resList.size(); i++) {
            if (i % 2 == 1) {
                ArrayList<Integer> list = resList.get(i);
                Collections.reverse(list);
            }
        }
        return resList;
    }
}

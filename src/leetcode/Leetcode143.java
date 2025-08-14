package leetcode;

import common.ListNode;
import common.PrintNode;

import java.util.Stack;

/**
 * 给定一个单链表 L：L0→L1→…→Ln-1→Ln ，
 * 将其重新排列后变为： L0→Ln→L1→Ln-1→L2→Ln-2→…
 * <p>
 * 你不能只是单纯的改变节点内部的值，而是需要实际的进行节点交换。
 * <p>
 * 链接：https://leetcode-cn.com/problems/reorder-list
 *
 * @author qijunlin
 * @date 2021/4/16 3:11 下午
 */

public class Leetcode143 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        ListNode l2 = new ListNode(2);
        l1.next = l2;
        l1.next.next = new ListNode(3);
        ListNode l4 = new ListNode(4);
        l1.next.next.next = l4;
        l4.next = new ListNode(5);

        Leetcode143 leetcode143 = new Leetcode143();
        leetcode143.reorderList(l1);
        PrintNode.printSingleNode(l1);
    }

    /**
     * 将链表放入到栈中并记录链表长度,交替从链表和栈中取值
     * 官方解答:
     * 方案一:
     * 用数组(线性表)比栈更好
     * 方案二:
     * 1.使用快慢指针来 O(N) 地找到链表的中间节点
     * 2.将原链表的右半端反转
     * 3.将原链表的两端合并
     *
     * @param head
     */
    public void reorderList(ListNode head) {
        if (head == null || head.next == null) {
            return;
        }
        Stack<ListNode> stack = new Stack<>();
        //创建临时节点用于遍历
        ListNode node = head;
        int size = 0;
        while (node != null) {
            stack.push(node);
            node = node.next;
            size++;
        }
        //临时节点用于遍历
        node = head;
        for (int i = 0; i < size / 2; i++) {
            ListNode pop = stack.pop();
            ListNode peek = stack.peek();
            peek.next = null;
            pop.next = node.next;
            node.next = pop;
            node = pop.next;
        }

    }
}

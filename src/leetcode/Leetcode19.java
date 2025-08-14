package leetcode;

import common.ListNode;

/**
 * https://leetcode-cn.com/problems/remove-nth-node-from-end-of-list/
 * 给你一个链表，删除链表的倒数第 n 个结点，并且返回链表的头结点。
 * <p>
 * 进阶：你能尝试使用一趟扫描实现吗？
 *
 * @author qijunlin
 * @date 2021/4/13 4:46 下午
 */

public class Leetcode19 {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(7);
        l1.next.next.next = new ListNode(3);
        l1.next.next.next.next = new ListNode(5);
        l1.next.next.next.next.next = new ListNode(6);
        Leetcode19 l = new Leetcode19();
        l.printNode(l1);
        l.removeNthFromEnd(l1, 3);
        System.out.println();
        l.printNode(l1);

    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode temp = new ListNode(0, head);
        ListNode temp1 = temp;
        ListNode temp2 = head;
        for (int i = 0; i < n; i++) {
            temp2 = temp2.next;
        }
        while (temp2 != null) {
            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        //temp1是要删除节点的前一个节点,要注意删除的是不是第一个节点
        temp1.next = temp1.next.next;
        return temp.next;
    }

    public void printNode(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
        }
    }
}

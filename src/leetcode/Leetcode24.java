package leetcode;

import common.ListNode;

/**
 * https://leetcode-cn.com/problems/swap-nodes-in-pairs/
 * 给定一个链表，两两交换其中相邻的节点，并返回交换后的链表。
 *
 * @author qijunlin
 * @date 2021/4/13 4:46 下午
 */

public class Leetcode24 {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(5);
        l1.next.next.next = new ListNode(8);
        l1.next.next.next.next = new ListNode(9);

        Leetcode24 l = new Leetcode24();
        l.printNode(l1);

        ListNode mergeKLists2 = l.swapPairs(l1);
        l.printNode(mergeKLists2);

    }

    public ListNode swapPairs(ListNode head) {
        ListNode top = new ListNode();
        top.next = head;
        ListNode pre=top;
        while (pre.next != null && pre.next.next != null) {
            ListNode node1 = pre.next;
            ListNode node2 = pre.next.next;
            pre.next = node2;
            node1.next = node2.next;
            node2.next = node1;
            pre = node1;
        }
        return top.next;
    }

    public void printNode(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
        }
        System.out.println();
    }
}

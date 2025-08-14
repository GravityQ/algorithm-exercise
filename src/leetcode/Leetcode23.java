package leetcode;

import common.ListNode;

/**
 * https://leetcode-cn.com/problems/merge-k-sorted-lists/
 * 给你一个链表数组，每个链表都已经按升序排列。
 *
 * 请你将所有链表合并到一个升序链表中，返回合并后的链表。
 * @author qijunlin
 * @date 2021/4/13 4:46 下午
 */

public class Leetcode23 {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(5);
        l1.next.next.next = new ListNode(8);
        l1.next.next.next.next = new ListNode(9);
        ListNode l2 = new ListNode(3);
        l2.next = new ListNode(6);
        l2.next.next = new ListNode(7);
        ListNode l3 = new ListNode(1);
        l3.next = new ListNode(4);
        l3.next.next = new ListNode(6);
        l3.next.next.next = new ListNode(8);
        ListNode[] lists = new ListNode[3];
        lists[0] = l1;
        lists[1] = l2;
        lists[2] = l3;
        Leetcode23 l = new Leetcode23();
        l.printNode(l1);
        System.out.println();
        l.printNode(l2);
        System.out.println();
        l.printNode(l3);
        System.out.println();
//        ListNode mergeKLists = l.mergeKLists(lists);
//        l.printNode(mergeKLists);
        ListNode[] lists2 = new ListNode[0];
        ListNode mergeKLists2 = l.mergeKLists(lists2);
        l.printNode(mergeKLists2);
    }

    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = new ListNode();
        ListNode temp = head;
        if (lists == null || lists.length == 0) {
            return null;
        }
        while (true) {
            //空链表的数量
            int nullNode = 0;
            // 最小节点的下标
            int index = 0;
            // 最小节点
            ListNode min = null;
            for (int i = 0; i < lists.length; i++) {
                //比较n个链表的头结点找到最小节点
                if (lists[i] != null) {
                    if (min == null || lists[i].val < min.val) {
                        min = lists[i];
                        index = i;
                    }
                } else {
                    nullNode++;
                }
            }
            if (nullNode == lists.length) {
                break;
            }
            temp.next = min;
            temp = temp.next;
            lists[index] = lists[index].next;
        }
        return head.next;
    }

    public void printNode(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
        }
    }
}

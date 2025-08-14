package leetcode;

import common.ListNode;
import common.PrintNode;

/**
 * https://leetcode-cn.com/problems/remove-duplicates-from-sorted-list-ii/
 * 存在一个按升序排列的链表，给你这个链表的头节点 head ，请你删除链表中所有存在数字重复情况的节点，只保留原始链表中 没有重复出现 的数字。
 * <p>
 * 返回同样按升序排列的结果链表。
 * 例:1->1->1->2->3
 * 返回:2->3
 *
 * @author qijunlin
 * @date 2021/4/15 3:20 下午
 */

public class Leetcode82 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);
        l1.next.next.next = new ListNode(3);
        l1.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next.next = new ListNode(5);

        Leetcode82 l = new Leetcode82();
        PrintNode.printSingleNode(l.deleteDuplicates(l1));


    }

    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        //定义一个空节点作为链表头
        ListNode h = new ListNode();
        //定义一个变量作为临时链表尾
        ListNode t = new ListNode();
        h.next = t;
        //定义一个节点用于去重
        ListNode n = head;
        while (n != null) {
            if (n.next != null && n.next.val == head.val) {
                n = n.next;
                continue;
            }
            if (n == head) {
                t.next = head;
                t = t.next;
            }
            head = n.next;
            n = n.next;
        }
        //将尾结点指向null
        t.next = null;

        return h.next.next;
    }

}

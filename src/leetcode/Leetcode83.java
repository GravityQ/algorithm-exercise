package leetcode;

import common.ListNode;
import common.PrintNode;

/**
 * https://leetcode-cn.com/problems/remove-duplicates-from-sorted-list/
 * 存在一个按升序排列的链表，给你这个链表的头节点 head ，请你删除所有重复的元素，使每个元素 只出现一次 。
 * 返回同样按升序排列的结果链表。
 * 例:1->1->1->2->3
 * 返回:1->2->3
 *
 * @author qijunlin
 * @date 2021/4/15 3:20 下午
 */

public class Leetcode83 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(3);
        l1.next.next.next = new ListNode(3);
        l1.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next.next = new ListNode(5);

        Leetcode83 l = new Leetcode83();
//        PrintNode.printSingleNode(l.deleteDuplicates(l1));
        PrintNode.printSingleNode(l.deleteDuplicates1(l1));


    }

    /**
     * 官方题解更加简洁
     * @param head
     * @return
     */
    public ListNode deleteDuplicates1(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        //定义一个节点作为遍历节点
        ListNode cur = head;
        while (cur.next != null) {
            if (cur.val == cur.next.val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        //定义一个节点作为头节点
        ListNode tump = new ListNode();
        tump.next = head;
        //定义一个用于遍历的临时节点
        ListNode t = head;
        //定义一个用于遍历的临时节点
        ListNode i = head;
        while (i != null) {
            if (i.next != null && i.next.val == t.val) {
                t.next = i.next;
            } else {
                t = i.next;
                head.next=t;
                head = head.next;
            }
            i = i.next;
        }
        return tump.next;
    }

}

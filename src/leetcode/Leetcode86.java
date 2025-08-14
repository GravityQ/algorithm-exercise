package leetcode;

import common.ListNode;
import common.PrintNode;

/**
 * 给你一个链表的头节点 head 和一个特定值 x ，请你对链表进行分隔，使得所有 小于 x 的节点都出现在 大于或等于 x 的节点之前。
 * <p>
 * 你应当 保留 两个分区中每个节点的初始相对位置。
 * <p>
 * 链接：https://leetcode-cn.com/problems/partition-list
 *
 * @author qijunlin
 * @date 2021/4/15 6:05 下午
 */

public class Leetcode86 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(1);
        l1.next.next = new ListNode(2);
        l1.next.next.next = new ListNode(3);
        l1.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next = new ListNode(4);
        l1.next.next.next.next.next.next = new ListNode(5);
        Leetcode86 leetcode86 = new Leetcode86();
        PrintNode.printSingleNode(leetcode86.partition(l1, 3));
    }

    /**
     * 我的思路:在一个链表里移动节点
     * 不要不舍得定义变量和空间!!!
     * 官方解法:
     * 定义两个哑节small,large点分别存储小于x和大于等于x节点的链表
     * small的尾节点指向large的头结点,large的尾结点指向null
     *
     * @param head
     * @param x
     * @return
     */
    public ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode smallHead = new ListNode();
        ListNode largeHead = new ListNode();
        ListNode small = smallHead;
        ListNode large = largeHead;
        while (head != null) {
            if (head.val < x) {
                small.next = head;
                small = small.next;
            } else {
                large.next = head;
                large = large.next;
            }
            head = head.next;
        }
        small.next = largeHead.next;
        large.next = null;
        return smallHead.next;

    }
}

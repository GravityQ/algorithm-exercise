package leetcode;

import common.ListNode;

/**
 * 给定一个链表，返回链表开始入环的第一个节点。 如果链表无环，则返回 null。
 * <p>
 * 为了表示给定链表中的环，我们使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。 如果 pos 是 -1，则在该链表中没有环。注意，pos 仅仅是用于标识环的情况，并不会作为参数传递到函数中。
 * <p>
 * 说明：不允许修改给定的链表。
 * 链接：https://leetcode-cn.com/problems/linked-list-cycle-ii
 *
 * @author qijunlin
 * @date 2021/4/16 3:11 下午
 */

public class Leetcode142 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(3);
        ListNode l2 = new ListNode(2);
        l1.next = l2;
        l1.next.next = new ListNode(0);
        ListNode l4 = new ListNode(-4);
        l1.next.next.next = l4;
        l4.next = l2;

        Leetcode142 leetcode141 = new Leetcode142();
        System.out.println(leetcode141.detectCycle(l1));
    }

    /**
     * 思路一:
     * 记录所有遍历过的节点,不符合进阶要求
     * 思路二:
     * 双指针,记录快慢指针
     * 从相遇点到入环点的距离加上 n-1 圈的环长，恰好等于从链表头部到入环点的距离。(数学推导见官方题解)
     * 多在纸上画一画图解!!!
     *
     * @param head
     * @return
     */
    public ListNode detectCycle(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode fast = head, slow = head;
        while (fast != null) {
            slow = slow.next;
            if (fast.next != null) {
                fast = fast.next.next;
            } else {
                return null;
            }
            if (fast == slow) {
                ListNode ptr = head;
                while (slow != ptr) {
                    slow = slow.next;
                    ptr = ptr.next;
                }
                return ptr;
            }
        }
        return null;
    }
}

package leetcode;

import common.ListNode;

/**
 * 给定一个链表，判断链表中是否有环。
 * <p>
 * 如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。
 * 为了表示给定链表中的环，我们使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。
 * 如果 pos 是 -1，则在该链表中没有环。注意：pos 不作为参数进行传递，仅仅是为了标识链表的实际情况。
 * <p>
 * 如果链表中存在环，则返回 true 。 否则，返回 false 。
 * 你能用 O(1)（即，常量）内存解决此问题吗？
 * 链接：https://leetcode-cn.com/problems/linked-list-cycle
 *
 * @author qijunlin
 * @date 2021/4/16 3:11 下午
 */

public class Leetcode141 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(3);
        ListNode l2 = new ListNode(2);
        l1.next = l2;
        l1.next.next = new ListNode(0);
        ListNode l4 = new ListNode(-4);
        l1.next.next.next = l4;
        l4.next = l2;

        Leetcode141 leetcode141 = new Leetcode141();
        System.out.println(leetcode141.hasCycle(l1));
    }

    /**
     * 思路:
     * 定义快慢节点fast,slow.fast一次跳两步,slow一次跳一步
     * slow==fast时证明有环
     *
     * 还有一种方案:记录所有遍历过的节点每次遍历再进行校验
     *
     * @param head
     * @return
     */
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        ListNode fast = head.next;
        ListNode slow = head;
        while (true) {
            if (fast == null||fast.next==null) {
                return false;
            }
            if (fast == slow) {
                return true;
            }
            fast = fast.next.next;
            slow = slow.next;
        }
    }
}

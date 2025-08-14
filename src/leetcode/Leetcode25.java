package leetcode;

import common.ListNode;

/**
 * https://leetcode-cn.com/problems/reverse-nodes-in-k-group/
 * 给你一个链表，每 k 个节点一组进行翻转，请你返回翻转后的链表。
 *
 * @author qijunlin
 * @date 2021/4/13 4:46 下午
 */

public class Leetcode25 {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(5);
        l1.next.next.next = new ListNode(8);
        l1.next.next.next.next = new ListNode(9);
//        l1.next.next.next.next.next = new ListNode(7);

        Leetcode25 l = new Leetcode25();
        l.printNode(l1);

        ListNode reverseKGroup = l.reverseKGroup(l1, 1);
        l.printNode(reverseKGroup);

    }

    public ListNode reverseKGroup(ListNode head, int k) {
        //创建新节点的头结点
        ListNode top = new ListNode();
        //这一次遍历的尾结点
        ListNode tail = head;
        while (head != null) {
            //下一次遍历的尾结点
            ListNode nextTail = head;
            ListNode temHead = new ListNode();
            int t = k;
            while (head != null && t != 0) {
                ListNode temp = head;
                head = head.next;
                temp.next = temHead.next;
                temHead.next = temp;
                t--;
            }
            if (top.next == null) {
                top.next = temHead.next;
                if (t != 0) {
                    //如果不是k的整数倍,把后面不足k个的节点反转
                    top.next = swapPairs(top.next);
                }
            } else {
                tail.next = temHead.next;
                if (t != 0) {
                    //如果不是k的整数倍,把后面不足k个的节点反转
                    tail.next = swapPairs(tail.next);
                }
            }

            tail = nextTail;
        }

        return top.next;
    }

    /**
     * 翻转链表 leetcode206
     *
     * @param head
     * @return
     */
    public ListNode swapPairs(ListNode head) {
        ListNode top = new ListNode();
        while (head != null) {
            ListNode temp = head;
            head = head.next;
            temp.next = top.next;
            top.next = temp;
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

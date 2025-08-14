package leetcode;

import common.ListNode;
import common.PrintNode;

/**
 * 给你单链表的头指针 head 和两个整数 left 和 right ，其中 left <= right 。请你反转从位置 left 到位置 right 的链表节点，返回 反转后的链表 。
 * <p>
 * 链接：https://leetcode-cn.com/problems/reverse-linked-list-ii
 * 下方是我的思路,查看官方题解,思路更清晰效率更高
 * @author qijunlin
 * @date 2021/4/16 10:54 上午
 */

public class Leetcode92 {
    public static void main(String[] args) {
        ListNode l1 = new ListNode(3);
        l1.next = new ListNode(5);
//        l1.next.next = new ListNode(3);
//        l1.next.next.next = new ListNode(4);
//        l1.next.next.next.next = new ListNode(5);
//        l1.next.next.next.next.next = new ListNode(4);
//        l1.next.next.next.next.next.next = new ListNode(5);
        Leetcode92 leetcode92 = new Leetcode92();
        PrintNode.printSingleNode(leetcode92.reverseBetween(l1, 1, 2));
    }

    /**
     * 定义三个新链表的哑节点,分别代表三段链表
     * 将三段链表连在一起
     *
     * @param head
     * @param left
     * @param right
     * @return
     */
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || head.next == null || left == right) {
            return head;
        }
        //第一段的头节点
        ListNode dummyNode1 = new ListNode();
        //第一段的尾节点
        ListNode node1 = null;
        //第二段的头节点
        ListNode dummyNode2 = new ListNode();
        //第二段的尾节点
        ListNode node2 = head;
        int i = 1;
        while (head != null) {
            if (i < left) {
                if (dummyNode1.next == null) {
                    dummyNode1.next = head;
                }
                node1 = head;
                node2 = head.next;
                i++;
                head = head.next;
                continue;
            }
            if (i >= left && i <= right) {
                ListNode temp = head;
                head = head.next;
                temp.next = dummyNode2.next;
                dummyNode2.next = temp;
                i++;
                continue;
            }
            break;
        }
        //拼接三段链表,需要判断三段是否为空,其中第二段肯定不为空
        if (node1 == null) {
            dummyNode1.next = dummyNode2.next;
        }else {
            node1.next = dummyNode2.next;
        }
        node2.next = head;
        return dummyNode1.next;
    }
}

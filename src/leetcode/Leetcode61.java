package leetcode;

import common.ListNode;

import java.util.Stack;

/**
 * https://leetcode-cn.com/problems/rotate-list/
 * 给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
 * 思路1:
 * 先遍历一遍链表求得链表长度l
 * 取k%l
 * <p>
 *
 * @author qijunlin
 * @date 2021/4/13 4:46 下午
 */

public class Leetcode61 {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(2);
        l1.next = new ListNode(4);
        l1.next.next = new ListNode(5);
        l1.next.next.next = new ListNode(8);
        l1.next.next.next.next = new ListNode(9);
        l1.next.next.next.next.next = new ListNode(7);

        Leetcode61 l = new Leetcode61();
//        l.printNode(l1);
//        ListNode rotateRight = l.rotateRight1(l1, 3);
//        l.printNode(rotateRight);
//        ListNode rotateRight2 = l.rotateRight2(l1, 3);
//        l.printNode(rotateRight2);
        ListNode rotateRight3 = l.rotateRight3(l1, 3);
        l.printNode(rotateRight3);

    }

    public ListNode rotateRight1(ListNode head, int k) {
        //以下情况不需要移动
        if (head == null || k <= 0 || k % getSize(head) == 0) {
            return head;
        }
        k = k % getSize(head);
        Stack<ListNode> stack = new Stack<>();
        while (head != null) {
            stack.push(head);
            head = head.next;
        }
        ListNode temp = new ListNode();
        ListNode tail = stack.peek();
        while (k != 0) {
            ListNode pop = stack.pop();
            pop.next = temp.next;
            temp.next = pop;
            k--;
        }
        while (!stack.empty()) {
            ListNode pop = stack.pop();
            pop.next = tail.next;
            tail.next = pop;
        }
        return temp.next;
    }

    /**
     * 思路2:
     * 定义变量top和h明确头结点
     * head节点向右移动k步
     * top到head即为实际移动的步数,将h和head同时向后移动至head.next=null
     * 将h到尾节点的部分放到节点前方
     *
     * @param head
     * @param k
     * @return
     */
    public ListNode rotateRight2(ListNode head, int k) {
        //以下情况不需要移动
        if (head == null || k <= 0 || k % getSize(head) == 0) {
            return head;
        }
        k = k % getSize(head);

        //定义一个变量top明确头结点
        ListNode top = head;
        //定义一个临时节点
        ListNode h = head;
        //head节点移动k步
        while (k != 0) {
            head = head.next;
            k--;
        }
        // h到head即为实际移动的步数,将h和head同时向后移动至head.next=null
        while (head.next != null) {
            head = head.next;
            h = h.next;
        }
        //h为新的尾结点,h.next为新的头结点
        ListNode newHead = h.next;
        h.next = null;
        head.next = top;
        return newHead;
    }

    /**
     * 官方题解
     * 思路3:
     * 将单向链表形成闭环
     * 从新链表的最后一个节点断开,即原链表(n−1)−(k%n)//单向链表只能一个方向
     *
     * @param head
     * @param k
     * @return
     */
    public ListNode rotateRight3(ListNode head, int k) {
        //以下情况不需要移动
        if (head == null || head.next == null || k <= 0) {
            return head;
        }
        //将单向链表形成闭环
        ListNode node = head;
        int size = 1;
        while (node.next != null) {
            node = node.next;
            size++;
        }
        k = size - k % size;
        //恰好不用移动
        if (k == size) {
            return head;
        }
        //形成闭环
        node.next = head;
        while (k > 0) {
            node = node.next;
            k--;
        }
        ListNode ret = node.next;
        node.next = null;
        return ret;
    }

    public int getSize(ListNode head) {
        int length = 0;
        while (head != null) {
            head = head.next;
            length++;
        }
        return length;
    }

    public void printNode(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
        }
        System.out.println();
    }
}

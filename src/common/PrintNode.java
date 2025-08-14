package common;

/**
 * 打印链表
 * @author qijunlin
 * @date 2021/4/15 3:47 下午
 */

public class PrintNode {
    public static void printSingleNode(ListNode node) {
        while (node != null) {
            System.out.print(node.val);
            node = node.next;
        }
        System.out.println();
    }
}

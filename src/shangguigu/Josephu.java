package shangguigu;


import common.ListNode;

/**
 * 设编号为 1，2，… n 的 n 个人围坐一圈，
 * 约定编号为 k（1<=k<=n）的人从 1 开始报数，数到 m 的那个人出列，
 * 它的下一位又从 1 开始报数，数到 m 的那个人又出列，依次类推，直到所有人出列为止，
 * 由此产生一个出圈编号的序列。
 *
 * @author qijunlin
 * @date 2021/4/16 5:23 下午
 */

public class Josephu {
    private static ListNode first = new ListNode(1);

    public static void main(String[] args) {
        try {
            System.out.println("我是try内部,我执行了");
            System.out.println("我是try内部,我执行了".hashCode());
            return;
        }finally {
            System.out.println("我是finally,我执行了");
        }
//        init(5);
//        PrintNode.printSingleNode(josephu(first, 2, 2));

    }

    public static ListNode josephu(ListNode first, int k, int m) {
        // 定义一个哑节点
        ListNode dummy = new ListNode();
        //新链表的尾结点
        ListNode node = dummy;

        //找到编号为k的节点
        for (int i = 2; i < k; i++) {
            first = first.next;
        }
        //数到m的节点出列
        int n = m - 1;
        while (first != null) {
            //找到m的前一个节点
            if (n == 0) {
                node.next = first.next;
                node = node.next;
                first.next = first.next.next;
                node.next = null;
                n = m-1;
            }
            first = first.next;
            n--;
        }
        return dummy.next;
    }

    /**
     * 构建环形链表
     *
     * @param nums
     */
    public static void init(int nums) {
        if (nums < 2) {
            throw new RuntimeException("成员个数必须大于1");
        }
        ListNode temp = first;
        for (int i = 2; i <= nums; i++) {
            ListNode boy = new ListNode(i);
            temp.next = boy;
            boy.next = first;
            temp = boy;
        }
    }
}

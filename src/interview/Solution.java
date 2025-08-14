package interview;

/**
 * 便利蜂面试题
 * 给定两个有序数组，顺序都是正序的，求两个数组合起来的正序第K个数。
 * <p>
 * 示例 1：
 * >输入 K = 5<br/>
 * >array1 = [1, 13, 16, 20]<br/>
 * >array2 = [2, 8, 12, 27]<br/>
 * >输出：13
 * <p>
 * 说明：<br/>
 * 两个数组内元素没有 0，找不到第 K 个数可以返回 0。
 */
public class Solution {

    public static int findK(int[] array1, int[] array2, int k) {
        int index1 = 0;
        int index2 = 0;
        while (index1 < array1.length && index2 < array2.length) {
            if (array1[index1] < array2[index2]) {
                if (k == 1) {
                    return array1[index1];
                }
                index1++;
            } else {
                if (k == 1) {
                    return array2[index2];
                }
                index2++;
            }
            k--;
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] array1 = {1, 13, 16, 20};
        int[] array2 = {2, 8, 12, 27, 29, 33};

        int ret = findK(array1, array2, 6);
        System.out.print("---");
        System.out.println(ret);
    }
}

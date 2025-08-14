package tuling;

import java.util.Arrays;

/**
 * 找出数组中三个数的最大乘积,可能有负数
 * 乘积不会越界
 *
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */
public class P9 {
    public static void main(String[] args) {
        P9 p = new P9();
        int[] array = {1, 7, 3, 6, 5, 6};
        System.out.println(p.solution1(array));
        System.out.println(Arrays.toString(array));
        System.out.println(p.solution(array));
        System.out.println(Arrays.toString(array));
    }

    /**
     * 普通思路:
     * 1.先将数组排序
     * 2.如果全是负数则是两个最小负数与最大负数相乘;
     * 如果有正有负,可能存在两个最小负数成一个最大正数
     * 如果全是正数则是三个最大数乘积;
     *
     * @param array
     * @return
     */
    private int solution(int[] array) {
        Arrays.sort(array);
        return Math.max(array[0] * array[1] * array[array.length - 1], array[array.length - 1] * array[array.length - 2] * array[array.length - 3]);
    }

    /**
     * 线性扫描: 时间复杂度o(n)
     * 根据上面分析可知最大值两个可能:
     * 两个最小值*一个最大值
     * 三个最大值相乘
     * 所以只需找到两个最小值和三个最大值即可
     * @param array
     * @return
     */
    private int solution1(int[] array) {
        //最小值
        int min1 = Integer.MAX_VALUE;
        //次小值
        int min2 = Integer.MAX_VALUE;
        //最大值
        int max1 = Integer.MIN_VALUE;
        //次大值
        int max2 = Integer.MIN_VALUE;
        //次次大值
        int max3 = Integer.MIN_VALUE;
        for (int i : array) {
            if (i < min1) {
                min2 = min1;
                min1=i;
            } else if (i < min2) {
                min2=i;
            }
            if (i > max1) {
                max3=max2;
                max2=max1;
                max1 = i;
            } else if (i > max2) {
                max3=max2;
                max2=i;
            } else if (i > max3) {
                max3 = i;
            }
        }
        return Math.max(min1 * min2 * max1, max1 * max2 * max3);
    }


}

package tuling;

import java.util.Arrays;

/**
 * 给定一个整数数组,编写一个能够返回数组"中心下标"的方法.
 * 满足这个下标的所有左侧元素相加等于所有右侧元素相加
 * 如果有多个中心下标,则返回最左边的中心下标(可能有负数)
 *
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */
public class P6 {
    public static void main(String[] args) {
        P6 p = new P6();
        int[] array = {1, 7, 3, 6, 5, 6};
        System.out.println(p.solution(array));
        System.out.println(Arrays.toString(array));
        System.out.println(p.solutionLeft(array));
        System.out.println(Arrays.toString(array));
    }

    /**
     * 找到一个即可,不是最左边的
     * 1.先找到中间下标,计算左右侧的元素之和
     * 2.如果左侧元素大于右侧元素,调整左右元素的和
     *
     * @param array
     * @return
     */
    public int solution(int[] array) {
        int index = array.length / 2;
        int left = 0, right = 0;
        for (int i = 0; i < index; i++) {
            left += array[i];
        }
        for (int i = index + 1; i < array.length; i++) {
            right += array[i];
        }
        if (left > right) {
            while (left > right) {
                left = left - array[index - 1];
                right = right + array[index+1];
                index--;
            }
        } else {
            while (left < right) {
                left = left + array[index - 1];
                right = right - array[index+1];
                index++;
            }
        }
        if (left == right) {
            return index;
        }
        return -1;
    }

    /**
     * 找到最左边的
     * @param array
     * @return
     */
    public int solutionLeft(int[] array) {

        int left = 0, right = 0;
        //求右侧总和
        for (int i = 1; i < array.length; i++) {
            right += array[i];
        }
        // 中心下标初始是0
        int index=0;
        while (left < right) {
            left += array[index];
            right -= array[index + 1];
            index++;
        }
        if (left == right) {
            return index;
        }
        return -1;
    }

}

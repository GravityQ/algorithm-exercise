package interview;

import java.util.Arrays;

/**
 * boss直聘笔试题,求两个有序数组的交集
 * fixme 有问题交集不一定是连续的
 * @author 齐军林
 * @date 2021/12/6 11:23 上午
 */
public class BossBefore {
    public static int[] retainAll(int[] array1, int[] array2) {

        int a = 0;
        int b = 0;
        while (a < array1.length && b < array2.length) {
            if (array1[a] < array2[b]) {
                a++;
            } else if (array1[a] > array2[b]) {
                b++;
            } else if (array1[a] == array2[b]) {
                a++;
                b++;
            }
        }
        return a>=b? Arrays.copyOfRange(array1, Math.abs(a-b), a):Arrays.copyOfRange(array2, Math.abs(a-b), b);
    }
}

package interview;

import java.util.Arrays;

/**
 * 合并两个有序数组,抖音三面我竟然没做出来,真实傻逼哦,自己活该
 * 当时只写了一个while循环一直懵在如何处理一个数组遍历到头的情况,忘了可以再写两个while循环来处理
 *
 * @author 齐军林
 * @date 2021/12/10 12:17 下午
 */
public class Douyin3 {
    public static void main(String[] args) {
        int[] array1 = {1, 3, 4, 6};
        int[] array2 = {2, 5, 7};
        Douyin3 d = new Douyin3();
//        System.out.println(Arrays.toString(d.solution(array1, array2)));
        System.out.println(Arrays.toString(d.solution2(array1, array2)));
    }

    public int[] solution(int[] array1, int[] array2) {
        int[] res = new int[array1.length + array2.length];
        int a = 0;
        int b = 0;
        int i = 0;
        while (a < array1.length && b < array2.length) {
            if (array1[a] < array2[b]) {
                res[i] = array1[a];
                a++;
            } else {
                res[i] = array2[b];
                b++;
            }
            i++;
        }
        while (a < array1.length) {
            res[i] = array1[a];
            a++;
            i++;
        }
        while (b < array2.length) {
            res[i] = array2[b];
            b++;
            i++;
        }
        return res;
    }

    // 两个for循环
    public int[] solution2(int[] array1, int[] array2) {
        int[] res = new int[array1.length + array2.length];
        int k = 0;
        int j = 0;
        for (int i = 0; i < res.length; i++) {
            if (k < array1.length && j < array2.length) {
                if (array1[k] < array2[j]) {
                    res[i] = array1[k];
                    k++;
                } else {
                    res[i] = array2[j];
                    j++;
                }
            } else if (k < array1.length) {
                res[i] = array1[k];
                k++;
            } else if (j < array2.length) {
                res[i] = array2[j];
                j++;
            }

        }
        return res;
    }
}

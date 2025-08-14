package tuling;

import java.util.Arrays;

/**
 * 一个有序数组,原地删除重复元素,使每个元素只出现一次,返回删除后的数组长度
 * 要求不能使用额外空间,空间复杂度o(1)
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */
public class P5 {
    public static void main(String[] args) {
        P5 p = new P5();
        int[] array = {1,1,2,2,3,3,3,4,5,6,6,7,9};
        System.out.println(p.solution1(array));
        System.out.println(Arrays.toString(array));
        System.out.println(p.solution(array));
        System.out.println(Arrays.toString(array));
    }

    /**
     * 删除重复元素并统计有序数组中不重复元素的个数
     * @param array
     * @return
     */
    public int solution(int[] array) {
        int i=0;
        for (int j = 1; j < array.length; j++) {
            if (array[i] != array[j]) {
                i++;
                array[i] = array[j];
            }
        }
        return i + 1;
    }
    /**
     * 统计有序数组中不重复元素的个数
     * @param array
     * @return
     */
    public int solution1(int[] array) {
        int cont = array.length;
        // 定义两个指针
        int left=0,right=1;
        while (right < array.length) {
            if (array[left] == array[right]) {
                cont--;
            }
            left++;
            right++;
        }
        return cont;
    }
}

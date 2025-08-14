package tuling;

import java.util.Arrays;

/**
 * 有序数组,找到两个数的和等于target,并返回他们的数组下标
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */
public class P11 {
    public static void main(String[] args) {
        P11 p = new P11();
        int[] array = {1, 7, 3, 6, 5, 6};
        int[] nums = {2, 3, 4};
        int target = 6;
        System.out.println(Arrays.toString(p.solution(nums, target)));
        System.out.println(Arrays.toString(p.solution(array, target)));
    }

    /**
     * 定义两个指针
     * @return
     */
    private int[] solution(int[] array,int target) {
        int low = 0, high = array.length - 1;
        while (low < high) {
            if (array[low] + array[high] == target) {
                return new int[]{low, high};
            }
            if (array[low] + array[high] > target) {
                high--;
            }else {
                low++;
            }
        }
        return new int[0];
    }


}

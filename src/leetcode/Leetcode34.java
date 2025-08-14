package leetcode;

import java.util.Arrays;

/**
 * 有序数组,有重复,第一次出现的目标数的下标
 *
 * @author qijunlin
 * @date 2020/10/14 7:57 下午
 */

public class Leetcode34 {
    public static void main(String[] args) {
        int[] array = {5,7,7,8,8,10};
        int k = 8;
        System.out.println(getKIndex(array, k));
        System.out.println(Arrays.toString(getKRange(array, k)));
    }

    /**
     * 第一次出现的目标数的下标
     *
     * @param array
     * @param k
     * @return
     */
    public static int getKIndex(int[] array, int k) {
        if (array == null || array.length == 0) {
            return -1;
        }
        int left = 0;
        int right = array.length - 1;
        if (array[right] < k) {
            return -1;
        }
        while (left < right) {
            int mid = (left + right) / 2;
            if (array[mid] < k) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        if (array[left] == k) {
            return left;
        } else {
            return -1;
        }
    }

    public static int[] getKRange(int[] array, int k) {
        if (array == null || array.length == 0) {
            return new int[]{-1, -1};
        }
        int leftSearch = binarySearch(array, k, true);
        int RightSearch = binarySearch(array, k, false);
        return new int[]{leftSearch, RightSearch};
    }

    /**
     * 二分查找法查找边界
     *
     * @param nums
     * @param target
     * @param lower  查找左边界
     * @return
     */
    public static int binarySearch(int[] nums, int target, boolean lower) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = (left + right) / 2;

            if (nums[mid] < target || (!lower && nums[mid] <= target)) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        if (!lower) {
            left = left - 1;
        }
        if (nums[left] == target) {
            return left;
        }
        return -1;
    }
}

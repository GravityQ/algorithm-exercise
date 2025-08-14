package interview;

/**
 * 给定一组不含重复元素的整数数组nums, 返回该数组所有可能的子集。
 * 输入 [1, 2, 3]
 * 输出 [[], [1], [2], [3], [1, 2], [1, 3], [2, 3], [1, 2, 3]]
 *
 * @author 齐军林
 * @date 2021/11/12 6:48 下午
 */
public class NoRepeat {

    //整数数组,有正负,连续子数组和最大值
    public int sloution(int[] array) {
        int pre = 0;
        int max = array[0];
        for (int right = 1; right < array.length; right++) {
            pre = Math.max(pre + array[right], array[right]);
            max = Math.max(pre, max);

        }
        return max;

    }
}

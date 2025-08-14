package interview;

/**
 * 给定一个升序整数数组,-6,-6,-6, -5,-4,-4,-3,-2,-1,1,1,3,7,找出绝对值只出现过一次的个数
 * {-5,-2,7} = 3
 * 空间复杂度O(1)
 * 不能使用hash
 *
 * @author 齐军林
 * @date 2021/12/15 2:54 下午
 */
public class XiaoMi3 {
    public static void main(String[] args) {
        int[] nums = {-6, -6, -6, -5, -4, -4, -3, -2, -1, 1, 1, 3, 7};
        XiaoMi3 m = new XiaoMi3();
        System.out.println(m.countDistinctAbs(nums));
        int[] nums1 = {7, 6, 6, 6, 5, 4, 4, 3, 2, 1, 1};
        System.out.println(m.countDistinctAbs1(nums1));
    }

    public int countDistinctAbs(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int i, j, count;
        i = 0;
        j = nums.length - 1;
        boolean preEqual = false;
        count = 0;
        while (i < j) {
            int left = Math.abs(nums[i]);
            int right = Math.abs(nums[j]);
            if (left == right) {
                preEqual = true;
                i++;
            } else if (left < right) {
                if (preEqual) {
                    preEqual = false;
                    j--;
                } else {
                    count++;
                    j--;
                }
            } else if (left > right) {
                if (preEqual) {
                    preEqual = false;
                    i++;
                } else {
                    count++;
                    i++;
                }
            }
        }

        return count;
    }

    /**
     * 全是正数的
     *
     * @param nums
     * @return
     */
    public int countDistinctAbs1(int[] nums) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int i = 0, j = 1, count = 0;
        //前面是否有相等数
        boolean preEqual = false;
        while (j < nums.length) {
            if (nums[i] == nums[j]) {
                preEqual = true;
                j++;
            } else {
                // 如果前面两个数相等
                if (preEqual) {
                    preEqual = false;
                } else {
                    //否则找i为只出现一次的数
                    count++;
                }
                i = j;
                j++;
            }
        }
        //最后一个
        if (!preEqual) {
            count++;
        }
        return count;
    }
}

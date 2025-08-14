package tuling;

import java.util.HashMap;
import java.util.Map;

/**
 * 动态规划题 打家劫舍
 * 你是一个专业的小偷，计划偷窃沿街的房屋。每间房内都藏有一定的现金，影响你偷窃的唯一制约因素就是相邻的房屋装有相互连通的防盗系统，如果两间相邻的房屋在同一晚上被小偷闯入，系统会自动报警。
 * <p>
 * 给定一个代表每个房屋存放金额的非负整数数组，计算你 不触动警报装置的情况下 ，一夜之内能够偷窃到的最高金额。
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/house-robber
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 *
 * @author 齐军林
 * @date 2021/9/2 8:58 上午
 */
public class p46_dynamic_LeetCode198 {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 1};
        int[] array1 = {2, 7, 9, 3, 1};
        p46_dynamic_LeetCode198 p = new p46_dynamic_LeetCode198();
        System.out.println(p.rob(array, array.length - 1));
        System.out.println(p.rob(array1, array1.length - 1));
        System.out.println("...................");
        System.out.println(p.rob1(array, array.length - 1));
        System.out.println(p.rob1(array1, array1.length - 1));
        System.out.println("...................");
        System.out.println(p.rob(array));
        System.out.println(p.rob(array1));
        System.out.println("...................");
        System.out.println(p.rob1(array));
        System.out.println(p.rob1(array1));
    }

    // 递归 类似于青蛙跳阶梯 当前结果取决于前面结果
    public int rob(int[] nums, int index) {
        if (nums == null || index < 0) {
            return 0;
        }
        if (index == 0) {
            return nums[0];
        }
        return Math.max(rob(nums, index - 1), rob(nums, index - 2) + nums[index]);
    }

    static Map<Integer, Integer> map = new HashMap<Integer, Integer>();


    // 递归剪枝
    public int rob1(int[] nums, int index) {
        if (map.get(index) != null) {
            return map.get(index);
        }
        if (nums == null || index < 0) {
            return 0;
        }
        if (index == 0) {
            return nums[0];
        }
        int max = Math.max(rob1(nums, index - 1), rob1(nums, index - 2) + nums[index]);
        map.put(index, max);
        return max;
    }

    // 动态规划
    public int rob(int[] nums) {
        int[] dp = new int[nums.length];
        //前两个值
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + nums[i]);
        }
        return dp[nums.length - 1];
    }

    // 动态规划 降低空间复杂度
    public int rob1(int[] nums) {
        //前两个值
        int prepre = nums[0];
        int pre = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++) {
            int temp = pre;
            pre = Math.max(pre, prepre + nums[i]);
            prepre = temp;
        }
        return pre;
    }
}

package dynamic_program;

import java.util.HashMap;

/**
 * 动态规划凑零钱
 * https://www.cnblogs.com/xiekun/p/12323450.html
 *
 * @author 齐军林
 * @date 2021/5/15 9:46 上午
 * <p>
 * 给定不同面额的硬币 coins 和一个总金额 amount。编写一个函数来计算可以凑成总金额所需的最少的硬币个数。如果没有任何一种硬币组合能组成总金额，返回 -1。
 * 输入: coins = [1, 2, 5], amount = 11，输出: 3 解释: 11 = 5 + 5 + 1
 * 输入: coins = [2], amount = 3，输出: -1
 */
public class CollectChange {
    public static void main(String[] args) throws Throwable {
        int amount = 11;
        int[] coins = {1, 2, 5};
        int result = collectChangeRecursion(coins, amount);
        System.out.println("result = " + result);
        int result1 = collectChange(coins, amount);
        System.out.println("result = " + result1);
    }

    /**
     * 递归方式
     * f(amount, coins) = f(amount-coins[0]) + 1 (这里的 1 代表选择了第一枚硬币)
     * 总递归方式:
     * f(amount, coins) = min{ f(amount - coins[i]) + 1) }, 其中 i 的取值为 0 到 coins 的大小，coins[i] 表示选择了此硬币, 1 表示选择了coins[i]  这一枚硬币
     *
     * @param coins
     * @param amount
     * @return
     */
    public static int collectChangeRecursion(int[] coins, int amount) {
        // 说明零钱刚好凑完
        if (amount == 0) {
            return 0;
        }

        // 说明没有满足的条件
        if (amount < 0) {
            return -1;
        }
        int result = Integer.MAX_VALUE;
        for (int i = 0; i < coins.length; i++) {
            int subMin = collectChangeRecursion(coins, amount - coins[i]);
            if (subMin == -1) continue;
            result = Math.min(subMin + 1, result);
        }
        // 说明没有符合问题的解
        if (result == Integer.MAX_VALUE) {
            return -1;
        }

        return result;
    }


    // 保存中间结果
    private static HashMap<Integer, Integer> map = new HashMap();

    /**
     * 剪枝优化后的递归
     * @param amount
     * @param coins
     * @return
     */
    // 带备忘录的递归求解
    private static int exchangeRecursive(int amount, int[] coins) {
        if (map.get(amount) != null) {
            return map.get(amount);
        }
        // 说明零钱已经凑完
        if (amount == 0) {
            return 0;
        }

        // 说明没有满足的条件
        if (amount < 0) {
            return -1;
        }

        int result = Integer.MAX_VALUE;
        for (int i = 0; i < coins.length; i++) {
            int subMin = exchangeRecursive(amount - coins[i], coins);
            if (subMin == -1) continue;
            result = Math.min(subMin + 1, result);
        }

        // 说明没有符合问题的解
        if (result == Integer.MAX_VALUE) {
            return -1;
        }

        map.put(amount, result);
        return result;
    }


    /**
     * 先从最大的加,不行再换小的
     * len=coins.length
     * f(i)=f(i-1)+f(i-2)+...+f(i-n)
     *
     * @param coins
     * @param amount
     * @return
     */
    public static int collectChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        // 初始化每个值为 amount+1，这样当最终求得的 dp[amount] 为 amount+1 时，说明问题无解
        for (int i = 0; i < amount + 1; i++) {
            dp[i] = amount + 1;
        }

        // 0 硬币本来就没有，所以设置成 0
        dp[0] = 0;

        for (int i = 0; i < amount + 1; i++) {
            for (int j = 0; j < coins.length; j++) {
                if (i >= coins[j]) {
                    dp[i] = Math.min(dp[i- coins[j]], dp[i]) + 1;
                }
            }
        }

        if (dp[amount] == amount + 1) {
            return -1;
        }
        return dp[amount];
    }
}

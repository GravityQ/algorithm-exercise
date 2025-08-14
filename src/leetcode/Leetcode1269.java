package leetcode;

/**
 * @author 齐军林
 * @date 2021/5/13 9:33 上午
 * 有一个长度为arrLen的数组，开始有一个指针在索引0 处。
 * <p>
 * 每一步操作中，你可以将指针向左或向右移动 1 步，或者停在原地（指针不能被移动到数组范围外）。
 * <p>
 * 给你两个整数steps 和arrLen ，请你计算并返回：在恰好执行steps次操作以后，指针仍然指向索引0 处的方案数。
 * <p>
 * 由于答案可能会很大，请返回方案数 模10^9 + 7 后的结果。
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps
 */
public class Leetcode1269 {
    public static void main(String[] args) {
        System.out.println(new Leetcode1269().numWays(200, 1000));
    }

    public int numWays(int steps, int arrLen) {
        final int MODULO = 1000000007;
        int maxColumn = Math.min(arrLen - 1, steps);
        int[][] dp = new int[steps + 1][maxColumn + 1];
        dp[0][0] = 1;
        for (int i = 1; i <= steps; i++) {
            for (int j = 0; j <= maxColumn; j++) {
                // 原地踏步一次
                dp[i][j] = dp[i - 1][j];
                // 向右一步得到
                if (j - 1 >= 0) {
                    dp[i][j] = (dp[i][j] + dp[i - 1][j - 1]) % MODULO;
                }
                // 向左一步
                if (j + 1 <= maxColumn) {
                    dp[i][j] = (dp[i][j] + dp[i - 1][j + 1]) % MODULO;
                }
            }
        }
        return dp[steps][0];
    }

    /**
     * 起始位置为 00，操作次数为 stepstep，即有初始化条件 f[step][0] = 1,  f[0][0] 则是我们的最终答案。
     * <p>
     * 不失一般性的考虑 f[i][j] 可以由哪些状态转移而来：
     * <p>
     * 由「原地」操作到达当前状态，消耗一次操作，此时由状态 f[i + 1][j] 转移而来
     * 由「向左」操作到达当前状态，消耗一次操作，此时由状态 f[i + 1][j + 1] 转移而来
     * 由「向右」操作到达当前状态，消耗一次操作，此时由状态 f[i + 1][j - 1] 转移而来
     * 求的是方案数，即最终的 f[i][j] 为三者累加值。
     * <p>
     * 同时我们发现 f[i][x] 依赖于 f[i + 1][y]，因此我们需要按照「stepstep 从大到小」的顺序进行转移。
     * <p>
     * 同时我们根据「最终回到下标 00 位置」可以推断出，最远到达的位置为 step / 2step/2（再远就回不来了）。将最远到达位置与数组最大下标取 minmin 即可确定维度 stepstep 的范围。
     * <p>
     * 作者：AC_OIer
     * 链接：https://leetcode-cn.com/problems/number-of-ways-to-stay-in-the-same-place-after-some-steps/solution/gong-shui-san-xie-xiang-jie-xian-xing-dp-m9q9/
     * 来源：力扣（LeetCode）
     * 著作权归作者所有。商业转载请联系作者获得授权，非商业转载请注明出处。
     *
     * @param steps
     * @param arrLen
     * @return
     */
    //dp[i][j]=dp[i−1][j−1]+dp[i−1][j]+dp[i−1][j+1]
    public int numWays1(int steps, int arrLen) {
        return 0;
    }
}

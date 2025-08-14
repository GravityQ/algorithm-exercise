package leetcode;

/**
 * @author 齐军林
 * @date 2021/5/13 5:22 下午
 * 给定一个数组 prices ，它的第 i 个元素prices[i] 表示一支给定股票第 i 天的价格。
 * <p>
 * 你只能选择 某一天 买入这只股票，并选择在 未来的某一个不同的日子 卖出该股票。设计一个算法来计算你所能获取的最大利润。
 * <p>
 * 返回你可以从这笔交易中获取的最大利润。如果你不能获取任何利润，返回 0 。
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/best-time-to-buy-and-sell-stock
 * 著作权归领扣网络所有。商业转载请联系官方授权，非商业转载请注明出处。
 */
public class Leetcode121 {

    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4,2,9};
        System.out.println(new Leetcode121().maxProfit(prices));
    }

    /**
     * 第一天获得的最大利润是0
     * 记录前i-1天的最低点价格minPrice
     * 第i天获得的最大利润f(i)=math.max(prices[i]-minPrice,f(i-1))
     *
     * @param prices
     * @return
     */
    public int maxProfit(int[] prices) {
        int minPrice = prices[0];
        int preRes = 0;
        int res = 0;
        for (int i = 1; i < prices.length; i++) {
            res = Math.max(preRes,prices[i]-minPrice);
            minPrice = Math.min(minPrice, prices[i]);
            preRes = res;
        }
        return Math.max(res, 0);
    }
}

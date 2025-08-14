package leetcode;

/**
 * @author 齐军林
 * @date 2021/5/13 3:29 下午
 *
 * 假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
 *
 * 每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
 */
public class Leetcode70 {
    public static void main(String[] args) {
        System.out.println(new Leetcode70().climbStairs(4));
    }

    /**
     * f(0)=1,f(1)=1,f(2)=f(1)+f(0)
     * @param n
     * @return
     */
    public int climbStairs(int n) {
        if (n <= 1) {
            return 1;
        }
        int pre = 1, ppre = 1;
        int res=0;
        for (int i = 2; i <= n; i++) {
            res = pre + ppre;
            ppre=pre;
            pre = res;
        }
        return res;
    }
}

package leetcode;

/**
 * @author 齐军林
 * @date 2021/5/14 9:31 上午
 * 三步问题。有个小孩正在上楼梯，楼梯有n阶台阶，小孩一次可以上1阶、2阶或3阶。实现一种方法，计算小孩有多少种上楼梯的方式。结果可能很大，你需要对结果模1000000007。
 * <p>
 * 来源：力扣（LeetCode）
 * 链接：https://leetcode-cn.com/problems/three-steps-problem-lcci
 * n=3,res=4
 * n=5,res=13
 */
public class Leetcode0801 {


    public static void main(String[] args) {
        System.out.println(new Leetcode0801().waysToStep(5));
    }

    /**
     * n=0,res=1
     * n=1,res=1
     * n=2,res=2
     * n=3,res=4
     * n=4,res=7
     * n=5,res=13
     * <p>
     * f(n)=f(n-1)+f(n-2)
     *
     * @param n
     * @return
     */
    public int waysToStep(int n) {
        if (n <= 2) {
            return n;
        }
        int p = 2, pp = 1, ppp = 1;
        int res = 2;
        for (int i = 3; i <= n; i++) {
            res = ((p + pp) % 1000000007 + ppp) % 1000000007;
            ppp = pp;
            pp = p;
            p = res;
        }
        return res % 1000000007;
    }
}

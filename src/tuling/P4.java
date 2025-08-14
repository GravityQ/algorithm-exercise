package tuling;

/**
 * 给定一个数,求小于这个数的素数的个数
 * @author 齐军林
 * @date 2021/7/27 4:59 下午
 */
public class P4 {
    public static void main(String[] args) {
        System.out.println(new P4().solution(100));
    }

    /**
     * 暴力算法
     * 从2到Math.sqrt(n)是否能被n整除即可
     * 埃氏筛选
     * 如果一个数k是素数,那么2*k,3*k...都是合数,记录这些数可以减少遍历
     * @param n
     * @return
     */
    public int solution(int n) {

        int count=0;
        //默认全都是false,即全是素数
        boolean[] isPrime = new boolean[n];
        for (int i = 2; i < n; i++) {
            if (!isPrime[i]) {
                count++;
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = true;
                }
            }
        }
        return count;

    }
}

package alternate_print;

import java.util.concurrent.Semaphore;

/**
 * Semaphore令牌可以初始化为0或负数,先发放令牌再获取令牌
 *
 * @author 齐军林
 * @date 2021/5/31 11:01 上午
 */
public class SemaphoreTest {
    static Semaphore sp = new Semaphore(-2);

    public static void main(String[] args) throws InterruptedException {
        while (sp.availablePermits() <= 0) {
            sp.release();
            System.out.println("增加一个令牌,剩余" + sp.availablePermits() + "个");
        }
        sp.acquire();
        System.out.println("用掉一个令牌,剩余" + sp.availablePermits() + "个");

    }


}

package shangguigu.juc;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * 线程池学习
 * @author 齐军林
 * @date 2021/7/16 3:58 下午
 */
public class ThreadPoolExecutorTest {
    public static void main(String[] args) throws Exception {
        ExecutorService fixedThreadPool = Executors.newFixedThreadPool(3);
        Future<?> submit = fixedThreadPool.submit(()->{
            return 111;
        });
        System.out.println(submit.get());

        Future<?> future = fixedThreadPool.submit(() -> System.out.println("没有返回值"));
        System.out.println(future.get());
        fixedThreadPool.execute(()->{});
        fixedThreadPool.shutdown();
    }
}

package java8.completefeture;

import java.util.concurrent.CompletableFuture;

/**
 * @author qijunlin
 * @date 2022/2/19 6:18 PM 周六
 */
public class RunSupply {
    public static void main(String[] args) throws Exception {
//        runTest();
        supplytest();
    }

    /**
     * 无返回值
     */
    public static void runTest() {
        CompletableFuture cf = CompletableFuture.runAsync(() -> {
            System.out.println(Thread.currentThread() + " start,time->" + System.currentTimeMillis());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }
            if (false) {
                throw new RuntimeException("test");
            } else {
                System.out.println(Thread.currentThread() + " exit,time->" + System.currentTimeMillis());
            }
        });
        System.out.println("main thread start,time->" + System.currentTimeMillis());
        //等待子任务执行完成
        try {
            System.out.println("run result->" + cf.join());
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("main thread exit,time->" + System.currentTimeMillis());

    }

    public static void supplytest() throws Exception {
        // 创建异步执行任务，有返回值
        CompletableFuture<Double> cf = CompletableFuture.supplyAsync(() -> {
            System.out.println(Thread.currentThread() + " start,time->" + System.currentTimeMillis());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
            }
            System.out.println(Thread.currentThread() + " exit,time->" + System.currentTimeMillis());
            return 1.2;

        });
        System.out.println("main thread start,time->" + System.currentTimeMillis());
        //等待子任务执行完成
        System.out.println("run result->" + cf.get());
        System.out.println("main thread exit,time->" + System.currentTimeMillis());
    }

}

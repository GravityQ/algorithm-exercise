package shangguigu.juc;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;

public class ForkJoinPoolDemo {
    /**
     * 生成一个计算任务，计算1+2+3.........+1000 * @param args
     */
    public static void main(String[] args) {
        //定义任务
        ForkJoinTaskExample taskExample = new ForkJoinTaskExample(1, 100000000);
        // 定义执行对象
        ForkJoinPool forkJoinPool = new ForkJoinPool();
        //加入任务执行
        long startTime = System.currentTimeMillis();
        ForkJoinTask<Long> result = forkJoinPool.submit(taskExample);
        System.out.println("forkjoin耗时:" + (System.currentTimeMillis() - startTime) + "ms");
        //输出结果
        try {
            System.out.println(result.get());
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            forkJoinPool.shutdown();
        }
        long res = 0;
        long startTime1 = System.currentTimeMillis();
        for (int i = 0; i <= 100000000; i++) {
            res += i;
        }
        System.out.println("单循环耗时:" + (System.currentTimeMillis() - startTime1) + "ms");
        System.out.println(res);
    }
}
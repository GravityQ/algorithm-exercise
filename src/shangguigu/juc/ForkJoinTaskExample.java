package shangguigu.juc;

import java.util.concurrent.RecursiveTask;

/**
 * fork/join 练习 多线程执行任务
 *
 * @author 齐军林
 * @date 2021/8/16 8:02 下午
 */
public class ForkJoinTaskExample extends RecursiveTask<Long> {
    private int start;
    private int end;
    private long sum;

    /**
     * 构造函数 * @param start * @param end
     */
    public ForkJoinTaskExample(int start, int end) {
        this.start = start;
        this.end = end;
    }

    /**
     * The main computation performed by this task. * * @return the result of the computation
     */
    @Override
    protected Long compute() {
//        System.out.println(Thread.currentThread()+"任务" + start + "=========" + end + "累加开始");
        //大于100个数相加切分,小于直接加
        if (end - start <= 1000000) {
            for (int i = start; i <= end; i++) {
                // 累加
                sum += i;
            }
        } else {
            // 切分为2块
            int middle = start + 1000000;
            //递归调用,切分为2个小任务
            ForkJoinTaskExample taskExample1 = new ForkJoinTaskExample(start, middle);
            ForkJoinTaskExample taskExample2 = new ForkJoinTaskExample(middle + 1, end);
            // 执行:异步
            taskExample1.fork();
            taskExample2.fork();
            // 同步阻塞获取执行结果
            sum = taskExample1.join() + taskExample2.join();
        }
//         加完返回
        return sum;
    }
}



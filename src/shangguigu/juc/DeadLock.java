package shangguigu.juc;

/**
 * 死锁的原因主要是：（1） 因为系统资源不足。（2） 进程运行推进的顺序不合适。（3） 资源分配不当等。
 * <p>
 * 产生死锁的必要条件：
 * 互斥条件：进程要求对所分配的资源进行排它性控制，即在一段时间内某资源仅为一进程所占用。
 * 请求和保持条件：当进程因请求资源而阻塞时，对已获得的资源保持不放。
 * 不剥夺条件：进程已获得的资源在未使用完之前，不能剥夺，只能在使用完时由自己释放。
 * 环路等待条件：在发生死锁时，必然存在一个进程--资源的环形链。
 *
 * @author 齐军林
 * @date 2021/7/16 5:36 下午
 */
public class DeadLock implements Runnable {
    private String lockA;
    private String lockB;

    private DeadLock(String lockA, String lockB) {
        this.lockA = lockA;
        this.lockB = lockB;
    }

    @Override
    public void run() {
        synchronized (lockA) {
            System.out.println(Thread.currentThread().getName() + "获取到"+lockA+"锁,等待获取"+lockB);
            synchronized (lockB) {
                System.out.println(Thread.currentThread().getName() + "获取到"+lockB+"锁,等待获取"+lockA);
            }
        }
    }

    public static void main(String[] args) {
        String lockA = "lockA";
        String lockB = "lockB";
        new Thread(new DeadLock(lockA, lockB),"A线程").start();
        new Thread(new DeadLock(lockB, lockA),"B线程").start();
    }
}

package shangguigu.spin_lock;

import java.util.concurrent.atomic.AtomicReference;

/**
 * 手写自旋锁
 *
 * @author 齐军林
 * @date 2021/7/13 10:38 上午
 */
public class SpinLock {

    private AtomicReference<Thread> atomicReference = new AtomicReference();

    public void lock() {
        Thread thread = Thread.currentThread();
        System.out.println(thread.getName() + "尝试获取锁");
        while (!atomicReference.compareAndSet(null, thread)) {
            System.out.println(thread.getName() + "获取锁失败");
        }
        System.out.println(thread.getName() + "获取锁成功");
    }

    public void unLock() {
        Thread thread = Thread.currentThread();
        System.out.println(thread.getName() + "解锁");
        atomicReference.compareAndSet(thread, null);
    }

    public static void main(String[] args) {
        SpinLock spinLock = new SpinLock();
        new Thread(() -> {
            spinLock.lock();
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            spinLock.unLock();
        }, "A线程").start();
        new Thread(() -> {
            spinLock.lock();
            spinLock.unLock();
        }, "B线程").start();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

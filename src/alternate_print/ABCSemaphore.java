package alternate_print;


import java.util.concurrent.Semaphore;

/**
 * ABC三个线程顺序输出，循环10遍。
 *
 * @author qijunlin
 * @date 2020/10/14 3:24 下午
 */

public class ABCSemaphore {

    private static Semaphore A = new Semaphore(1);
    private static Semaphore B = new Semaphore(1);
    private static Semaphore C = new Semaphore(1);

    public static void main(String[] args) {
        try {
            B.acquire();
            C.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
//        A.release(); 加上这条双条输出:A0,A1,B0,B1,C0,C1....
        new ThreadA().start();
        new ThreadB().start();
        new ThreadC().start();
    }

    static class ThreadA extends Thread {

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                try {
                    A.acquire();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("A" + i);
                B.release();
            }

        }
    }

    static class ThreadB extends Thread {

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                try {
                    B.acquire();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("B" + i);
                C.release();
            }

        }
    }

    static class ThreadC extends Thread {

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                try {
                    C.acquire();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("C" + i);
                A.release();
            }

        }
    }
}

package alternate_print;

/**
 * 三个个线程交替打印
 *
 * @author qijunlin
 * @date 2020/9/19 4:36 下午
 */

public class AlternatePrint3 {

    public final Object lock = new Object();
    //不用volatile修饰也可以
    public int adone = 0;
    public int index = 1;

    class A implements Runnable {

        @Override
        public void run() {
            for (int i = 0; i < 50; i++) {
                synchronized (lock) {
                    while (adone != 0) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("A:" + index);
                    adone = 1;
                    index++;
                    lock.notifyAll();
                }
            }

        }
    }

    class B implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 50; i++) {
                synchronized (lock) {
                    while (adone != 1) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("B:" + index);
                    adone = 2;
                    index++;
                    lock.notifyAll();
                }
            }

        }
    }

    class C implements Runnable {
        @Override
        public void run() {
            for (int i = 0; i < 50; i++) {
                synchronized (lock) {
                    while (adone != 2) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    System.out.println("C:" + index);
                    adone = 0;
                    index++;
                    lock.notifyAll();
                }
            }

        }
    }

    public static void main(String[] args) {
        AlternatePrint3 print = new AlternatePrint3();
        Thread threadA = new Thread(print.new A());
        Thread threadB = new Thread(print.new B());
        Thread threadC = new Thread(print.new C());
        threadA.start();
        threadB.start();
        threadC.start();
    }
}

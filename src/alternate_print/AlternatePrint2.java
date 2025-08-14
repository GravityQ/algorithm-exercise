package alternate_print;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * 两个线程交替打印
 * 采用自旋锁,
 *
 * @author qijunlin
 * @date 2020/9/19 4:36 下午
 */

public class AlternatePrint2 {

    public volatile boolean adone = true;
    public AtomicInteger index = new AtomicInteger(1);

    class A implements Runnable {

        @Override
        public void run() {
            //这里判断index<100,可能有问题
            while (true && index.get() <= 100) {
                while (adone) {
                    System.out.println("A线程 " + index.getAndIncrement());
                    adone = false;
                }
            }
        }


    }


    class B implements Runnable {
        @Override
        public void run() {
            while (true && index.get() <= 100) {
                while (!adone) {
                    System.out.println("B线程 " + index.getAndIncrement());
                    adone = true;
                }
            }


        }

    }

    public static void main(String[] args) {
        AlternatePrint2 print2 = new AlternatePrint2();
        A a = print2.new A();
        B b = print2.new B();
        new Thread(a).start();
        new Thread(b).start();
    }
}

package shangguigu.jvm;

/**
 * -Xss:
 * Exception in thread "main" java.lang.StackOverflowError
 * 	at shangguigu.jvm.StackOverFlower.run(StackOverFlower.java:13)
 * 	at shangguigu.jvm.StackOverFlower.run(StackOverFlower.java:13)
 *
 * @author 齐军林
 * @date 2021/7/19 9:19 上午
 */
public class StackOverFlower {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        run();
    }
}

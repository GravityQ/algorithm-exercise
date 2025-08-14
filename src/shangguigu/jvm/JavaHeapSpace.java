package shangguigu.jvm;

import java.util.Random;

/**
 * -Xms5m -Xmx5m
 *
 * Exception in thread "main" java.lang.OutOfMemoryError: Java heap space
 * 	at java.util.Arrays.copyOf(Arrays.java:3332)
 * @author 齐军林
 * @date 2021/7/19 9:22 上午
 */
public class JavaHeapSpace {

    public static void main(String[] args) {
        String s = "String";
        while (true) {

            s += s + new Random().nextInt(1000) + new Random().nextInt(30000);
        }
    }

}

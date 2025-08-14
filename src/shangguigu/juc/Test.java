package shangguigu.juc;

/**
 * @author 齐军林
 * @date 2021/8/17 9:45 上午
 */
public class Test {
    static int i = 1;

    static {
        i = 0;
        System.out.println(i);
    }
}

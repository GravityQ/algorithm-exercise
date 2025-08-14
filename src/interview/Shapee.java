package interview;

/**
 * @author 齐军林
 * @date 2021/11/12 6:40 下午
 */
public class Shapee {
    // 懒汉式
    // 饿汉式
    // 枚举
    // double check

    private static  volatile Shapee shapee=null;

    private Shapee() {

    }

    public static Shapee getInstance() {
        if (shapee == null) {
            synchronized (Shapee.class) {
                if (shapee == null) {
                    shapee=new Shapee();
                }
            }
        }
        return shapee;
    }


}

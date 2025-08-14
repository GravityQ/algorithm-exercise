package interview;

import java.util.HashMap;

/**
 * @author 齐军林
 * @date 2021/12/9 3:13 下午
 */
public class Boss {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            new Thread(()->{
                System.out.println(incr("key"));
            }).start();
        }
    }
    static  HashMap<String, Integer> map = new HashMap<>();
    // 线程安全
    static synchronized int incr(String key) {
        Integer num = map.get(key);
        if (num == null) {
            num=0;
        }
        map.put(key, num + 1);
        return num + 1;
    }
}

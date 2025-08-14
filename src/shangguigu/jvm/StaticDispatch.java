package shangguigu.jvm;

import java.util.Random;

/**
 * 深入理解虚拟机第3版8.3.2
 *
 * @author 齐军林
 * @date 2021/8/20 9:05 上午
 */
public class StaticDispatch {
    static abstract class Human {
    }

    static class Man extends Human {
    }

    static class Woman extends Human {
    }

    public void sayHello(Human guy) {
        System.out.println("hello guy!");
    }

    public void sayHello(Man guy) {
        System.out.println("hello gentleman!");
    }

    public void sayHello(Woman guy) {
        System.out.println("hello lady!");
    }

    public static void main(String[] args) {
        Human man = new Man();
        Human woman = new Woman();
        StaticDispatch dispatch = new StaticDispatch();
        dispatch.sayHello(man);
        dispatch.sayHello(woman);

        Human human = new Random().nextBoolean() ? new Man() : new Woman();
        dispatch.sayHello((Man)human);
        dispatch.sayHello((Woman) human);
//        Man man1 = new Man();
//        Woman woman1 = new Woman();
//        dispatch.sayHello(man1);
//        dispatch.sayHello(woman1);
    }
}

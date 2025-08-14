package shangguigu.jvm;

/**
 * 字段不参与多态
 *
 * @author 齐军林
 * @date 2021/8/23 8:28 上午
 */
public class FileHasNoPolymorphic {
    static class Father {
        public int money = 1;

        public Father() {
            this.money = 2;
            showTheMoney();
        }

        public void showTheMoney() {
            System.out.println("i am father, i have $" + money);
        }
    }

    static class Son extends Father {
        public  int money = 3;

        public Son() {
            this.money = 4;
            showTheMoney();
        }

        public void showTheMoney() {
            System.out.println("i am son, i have $" + money);
        }
    }

    public static void main(String[] args) {
        Father gay = new Son();
        System.out.println("this gay has $"+gay.money);
    }
}

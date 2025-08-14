package atomicreference;


import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class BankCard {

    private LongAdder account = new LongAdder();
    private AtomicInteger money = new AtomicInteger(0);

    // 构造函数初始化 accountName 和 money
    public BankCard(Long account, int money) {
        this.account.add(account);
        this.money.set(money);
    }


    // 不提供任何修改个人账户的 set 方法，只提供 get 方法


    public Long getAccount() {
        return account.longValue();
    }

    public int getMoney() {
        return money.get();
    }

    // 重写 toString() 方法， 方便打印 BankCard
    @Override
    public String toString() {
        return "BankCard{" +
                "accountName='" + account + '\'' +
                ", money='" + money + '\'' +
                '}';
    }

    public BankCard update(int finalI, int i) {
        this.account.add(finalI);
        this.money.addAndGet(i);
        if (this.account.longValue() != this.getMoney()) {
            System.out.println("错误,错误,错误"+this);
        }
        return this;
    }
}
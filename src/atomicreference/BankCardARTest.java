package atomicreference;

import java.util.concurrent.atomic.AtomicReference;

public class BankCardARTest {

    private static final AtomicReference<BankCard> bankCardRef = new AtomicReference<>(new BankCard(1L, 1));

    public static void main(String[] args) {

        for (int i = 0; i < 100; i++) {
            new Thread(() -> {

                    // 使用 AtomicReference.get 获取
                    bankCardRef.get().update(1,1);

                    // 使用 CAS 乐观锁进行非阻塞更新
                    System.out.println(bankCardRef);

            }).start();
        }
    }
}
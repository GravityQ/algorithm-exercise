package shangguigu;

/**
 * 使用数组实现队列功能
 * front：指向队列的第一个元素，初始值为0；
 * rear：指向队列最后一个元素的下一个位置，且该位置为保留位，不会被数据占用；
 * 当队列满时，rear 应该指向 front 的前一个位置，即  (rear + 1) % maxSize == front（）；
 *
 * @author qijunlin
 * @date 2021/4/13 10:41 上午
 */

public class ArrayQueue<E> {
    //容量
    private int cap = 0;

    private Object[] element;

    /**
     * items index for next take, poll, peek or remove
     */
    int takeIndex;

    /**
     * items index for next put, offer, or add
     */
    int putIndex;

    public ArrayQueue(int cap) {
        this.cap = cap;
        this.takeIndex = 0;
        this.putIndex = 0;
    }

    public int size() {
        return (putIndex - takeIndex + cap) % cap;
    }

    public boolean isEmpty() {
        return takeIndex == putIndex;
    }

    public boolean isFull() {
        return (putIndex + 1) % cap == takeIndex;
    }


    public boolean add(E o) {
        if (element == null) {
            this.element = new Object[cap];
        }
        if (isFull()) {
            System.out.println("队列已满");
            return false;
        }
        element[putIndex] = o;
        putIndex = (putIndex + 1) % cap;
        return true;
    }


    public E remove() {
        if (isEmpty()) {
            System.out.println("队列已空");
            return null;
        }
        E e = (E) element[takeIndex];
        takeIndex = (takeIndex + 1) % cap;
        return e;

    }

    /**
     * 打印队列中的元素
     */
    public void show() {
        if (isEmpty()) {
            System.out.println("The queue is empty.");
            return;
        }
        for (int i = takeIndex; i < takeIndex + size(); i++) {
            System.out.printf("arr[%d]=%d\n", i % cap, element[i % cap]);
        }
    }

    /**
     * 打印队列头部元素
     */
    public void head() {
        if (isEmpty()) {
            System.out.println("The queue is empty.");
            return;
        }
        System.out.println("head: " + element[takeIndex]);
    }
}

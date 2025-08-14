package leetcode;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * java自带LinkedHashMap实现lru
 *
 * @author qijunlin
 * @date 2020/12/5 2:27 下午
 */

public class LeetcodeLruLinkedHashMap extends LinkedHashMap<Integer, Integer> {
    //容量
    private int capacity;

    public LeetcodeLruLinkedHashMap(int capacity) {
        super(capacity, 0.75F, true);
        this.capacity = capacity;
    }

    public int get(int key) {
        // return Optional.ofNullable(super.get(key)).orElse(-1);
        return super.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        super.put(key, value);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
        return super.size() > this.capacity;
    }

    public static void main(String[] args) {
    }


}

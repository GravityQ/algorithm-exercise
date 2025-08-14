package interview;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author 齐军林
 * @date 2021/12/1 9:06 下午
 */
public class DouyinLRU extends LinkedHashMap<String, Integer> {
    int cap;

    public DouyinLRU(int cap) {
        super(cap,0.75F,true);
        this.cap=cap;
    }

    public Integer get(String key) {
        return super.get(key);
    }

    public void putCach(String key, Integer value) {
        super.put(key, value);
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<String, Integer> eldest) {
        return this.cap < super.size();
    }
}

package interview;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 喜马拉雅二面
 * 按照字符出现次数排序，返回第k个字符。如果字符出现次数相同按照字符出现的顺序排序
 * @author 齐军林
 * @date 2021/11/16 2:27 下午
 */
public class TopK {

    public static void main(String[] args) {
        String[] array = {"a", "b", "b", "c", "c","c","d","d"};
        TopK topK = new TopK(array);
        System.out.println(topK.getK(3));
    }

    class Node {
        String key;
        Integer value;

        Node(String key, Integer value) {
            this.key = key;
            this.value = value;
        }

        public String getKey() {
            return key;
        }

        public Integer getValue() {
            return value;
        }

        public void setValue(Integer value) {
            this.value = value;
        }
    }

    private LinkedHashMap<String, Node> hashMap = null;

    private String[] v = null;

    TopK(String[] values) {
        hashMap = new LinkedHashMap<>(values.length - 1);
        for (String value : values) {
            if (hashMap.get(value) != null) {
                Node node = hashMap.get(value);
                node.setValue(node.getValue() + 1);
            } else {
                hashMap.put(value, new Node(value, 1));
            }
        }
        List<Node> list = hashMap.values().stream().sorted((n1, n2) -> n2.getValue() - n1.getValue()).collect(Collectors.toList());
        v = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            v[i] = list.get(i).getKey();
        }

    }

    String getK(int k) {
        if (k < 1) {
            return "";
        }
        return v[k - 1];
    }
}

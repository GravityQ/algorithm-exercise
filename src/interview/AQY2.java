package interview;


import java.util.HashMap;

/**
 * 2-5点 二分之一,2-3点 四分一,3-4点 四分子一
 * 2-5点 二分之一,2-4点 四分一,4-5点 四分子一
 * 实现栈的功能,先入后出
 *
 * @author 齐军林
 * @date 2021/11/12 7:31 下午
 */
public class AQY2 {

    public Node first = null;

    /**
     * 链表形式的栈结构,缺点占用内存.无限容量容易造成内存泄漏
     */
    public class Node {
        public Integer value;
        public Node next;

        public Node(Integer value) {
            this.value = value;
        }

    }

    public void push(int a) {
        Node node = new Node(a);
        node.next = first;
        first = node;
    }

    public Integer pop(int a) {
        if (first != null) {
            Integer value = first.value;
            first = first.next;
            return value;
        }
        return null;
    }

    /**
     * 模式匹配
     * @param str
     * @param p
     * @return
     */
    // 字符串"abc","deq","medmee","baqq","dkd"    匹配模板abb
    public boolean solution(String str, String p) {
        HashMap<String, String> hashMap = new HashMap<>();
        char[] pChars = p.toCharArray();
        char[] strChars = str.toCharArray();
        for (int i = 0; i < pChars.length; i++) {
            if (hashMap.get(Character.toString(pChars[i])) == null) {
                hashMap.put(Character.toString(pChars[i]), Character.toString(strChars[i]));
            }
        }
        int sIndex = 0;
        int pIndex = 0;
        while (sIndex < str.length()) {
            if (hashMap.get(Character.toString(pChars[pIndex])) != null && hashMap.get(Character.toString(pChars[pIndex])).equals(Character.toString(strChars[sIndex]))) {
                pIndex++;
                sIndex++;
            }else {
                sIndex=sIndex-pIndex+1;
                pIndex=0;
            }
            if (pIndex == pChars.length) {
                return true;
            }
        }
        return false;
    }
}

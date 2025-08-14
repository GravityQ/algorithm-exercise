package interview;

/**
 * 实现String的indexOf方法
 * @author 齐军林
 * @date 2021/12/13 5:30 下午
 */
public class GuaZi3 {
    public int indexOf(String str, String p) {
        if (str == null || p == null || str.length() < p.length()) {
            return -1;
        }
        int a = 0;
        char[] chars = str.toCharArray();
        char[] pChars = p.toCharArray();
        while (a < chars.length) {
            int c = a;
            int b = 0;
            while (chars[c] == pChars[b]) {
                if (b == pChars.length - 1) {
                    return a;
                }
                c++;
                b++;
            }
            a++;
        }
        return -1;
    }
}

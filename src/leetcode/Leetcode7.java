package leetcode;

/**
 * 给定一个字符串 s，找到 s 中最长的回文子串。你可以假设 s 的最大长度为 1000。
 * 输入: "babad"
 * 输出: "bab"
 * 对于一个子串而言，如果它是回文串，并且长度大于 22，那么将它首尾的两个字母去除之后，它仍然是个回文串。
 *
 * @author qijunlin
 * @date 2020/12/5 3:11 下午
 */

public class Leetcode7 {
    public static void main(String[] args) {
        int x = -21;
        System.out.println(reverse1(x));
    }

    public static int reverse(int x) {
        String s = String.valueOf(x);
        boolean a = false;
        if (s.startsWith("-")) {
            s = s.substring(1);
            a = true;
        }
        char[] array = s.toCharArray();
        int start = 0, end = array.length - 1;
        while (start < end) {
            //交换位置
            char t = array[end];
            array[end] = array[start];
            array[start] = t;
            start++;
            end--;
        }
        Long value = Long.valueOf(a ? "-" + new String(array) : new String(array));
        return (value > Integer.MAX_VALUE || value < Integer.MIN_VALUE) ? 0 : value.intValue();
    }

    /**
     * 官方解法
     * @param x
     * @return
     */
    public static int reverse1(int x) {
        int rev = 0;
        while (x != 0) {
            int pop = x % 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && pop > 7)) {
                return 0;
            }
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && pop < -8)) {
                return 0;
            }
            rev = rev * 10 + pop;
            x /= 10;
        }
        return rev;
    }

}

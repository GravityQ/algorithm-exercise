package leetcode;

import java.util.ArrayList;

/**
 * 给定一个字符串 s，找到 s 中最长的回文子串。你可以假设 s 的最大长度为 1000。
 * 输入: "babad"
 * 输出: "bab"
 * 对于一个子串而言，如果它是回文串，并且长度大于 22，那么将它首尾的两个字母去除之后，它仍然是个回文串。
 *
 * @author qijunlin
 * @date 2020/12/5 3:11 下午
 */

public class Leetcode6 {
    public static void main(String[] args) {
        String s = "aacabdkacaa";

    }

    public String convert(String s, int numRows) {
        if (numRows==1) {
            return s;
        }
        // 每一行的数据都记录到一个list里
        ArrayList<StringBuilder> rows = new ArrayList<>();
        for (int i = 0; i < Math.min(numRows, s.length()); i++) {
            rows.add(new StringBuilder());
        }
        int curRow=0;
        boolean goingDown = false;
        for (char c : s.toCharArray()) {
            // 第几行数据
            rows.get(curRow).append(c);
            if (curRow == 0 || curRow == numRows - 1) {
                goingDown = !goingDown;
            }
            // 如果向下就+1,向上就-1
            curRow += goingDown ? 1 : -1;
        }
        StringBuilder ret = new StringBuilder();
        for (StringBuilder row : rows) {
            ret.append(row);
        }
        return ret.toString();
    }
}
